package be.kdg.backend.common.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class KeycloakService {

    @Value("${keycloak.admin-api-uri:http://localhost:8180/admin/realms/keepdishesgoing}")
    private String keycloakAdminUri;

    @Value("${keycloak.admin-username:admin}")
    private String keycloakAdminUsername;

    @Value("${keycloak.admin-password:admin}")
    private String keycloakAdminPassword;

    private final RestTemplate restTemplate = new RestTemplate();

    public String createUserWithRole(String username, String email, String firstName, String lastName, String password, String role) {
        String adminToken = getAdminAccessToken();

        String userId = createKeycloakUser(adminToken, username, email, firstName, lastName, password);

        assignRole(adminToken, userId, role);

        return userId;
    }

    private String getAdminAccessToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "admin-cli");
        body.add("username", keycloakAdminUsername);
        body.add("password", keycloakAdminPassword);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                "http://localhost:8180/realms/master/protocol/openid-connect/token",
                HttpMethod.POST,
                entity,
                Map.class
        );

        return (String) response.getBody().get("access_token");
    }

    private String createKeycloakUser(String adminToken, String username, String email, String firstName, String lastName, String password) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(adminToken);

        Map<String, Object> userRepresentation = Map.of(
                "username", username,
                "email", email,
                "firstName", firstName,
                "lastName", lastName,
                "enabled", true,
                "credentials", List.of(Map.of(
                        "type", "password",
                        "value", password,
                        "temporary", false
                ))
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(userRepresentation, headers);

        ResponseEntity<Void> response = restTemplate.exchange(
                keycloakAdminUri + "/users",
                HttpMethod.POST,
                entity,
                Void.class
        );

        String location = response.getHeaders().getLocation().toString();
        return location.substring(location.lastIndexOf('/') + 1);
    }

    private void assignRole(String adminToken, String userId, String roleName) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(adminToken);

        ResponseEntity<List> rolesResponse = restTemplate.exchange(
                keycloakAdminUri + "/roles/" + roleName,
                HttpMethod.GET,
                new HttpEntity<>(headers),
                List.class
        );

        Map<String, Object> role = (Map<String, Object>) rolesResponse.getBody();

        HttpEntity<List<Map<String, Object>>> entity = new HttpEntity<>(
                List.of(role),
                headers
        );

        restTemplate.exchange(
                keycloakAdminUri + "/users/" + userId + "/role-mappings/realm",
                HttpMethod.POST,
                entity,
                Void.class
        );
    }
}
