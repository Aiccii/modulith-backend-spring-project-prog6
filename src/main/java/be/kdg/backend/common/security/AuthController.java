package be.kdg.backend.common.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Value("${keycloak.token-uri:http://localhost:8180/realms/keepdishesgoing/protocol/openid-connect/token}")
    private String keycloakTokenUri;

    @Value("${keycloak.logout-uri:http://localhost:8180/realms/keepdishesgoing/protocol/openid-connect/logout}")
    private String keycloakLogoutUri;

    @Value("${keycloak.client-id:backend-client}")
    private String clientId;

    @Value("${keycloak.client-secret:KWwpNDJKQNPxCEZXINHfhG4FyFLyOZnq}")
    private String clientSecret;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninRequest request) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("grant_type", "password");
            body.add("client_id", clientId);
            body.add("client_secret", clientSecret);
            body.add("username", request.username());
            body.add("password", request.password());

            HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);

            // Call Keycloak token endpoint
            ResponseEntity<Map> response = restTemplate.exchange(
                    keycloakTokenUri,
                    HttpMethod.POST,
                    entity,
                    Map.class
            );

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                Map<String, Object> tokenResponse = response.getBody();
                return ResponseEntity.ok(new SigninResponse(
                        (String) tokenResponse.get("access_token"),
                        (String) tokenResponse.get("refresh_token"),
                        (Integer) tokenResponse.get("expires_in"),
                        (Integer) tokenResponse.get("refresh_expires_in"),
                        (String) tokenResponse.get("token_type")
                ));
            }

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid credentials"));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Authentication failed: " + e.getMessage()));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody LogoutRequest request) {
        try {
            // Prepare request to Keycloak logout endpoint
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("client_id", clientId);
            body.add("client_secret", clientSecret);
            body.add("refresh_token", request.refreshToken());

            HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);

            ResponseEntity<Void> response = restTemplate.exchange(
                    keycloakLogoutUri,
                    HttpMethod.POST,
                    entity,
                    Void.class
            );

            if (response.getStatusCode().is2xxSuccessful()) {
                return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
            }

            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Logout failed"));

        } catch (Exception e) {
            return ResponseEntity.ok(Map.of(
                    "message", "Client-side logout recommended",
                    "details", "Server logout failed: " + e.getMessage()
            ));
        }
    }

    public record SigninRequest(String username, String password) {}

    public record LogoutRequest(String refreshToken) {}

    public record SigninResponse(
            String accessToken,
            String refreshToken,
            Integer expiresIn,
            Integer refreshExpiresIn,
            String tokenType
    ) {}
}
