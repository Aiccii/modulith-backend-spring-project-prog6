package be.kdg.backend.common.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class KeycloakRealmRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        // Get the realm_access claim from the JWT
        Map<String, Object> realmAccess = (Map<String, Object>) jwt.getClaims().get("realm_access");

        // If realm_access doesn't exist, return empty collection
        if (realmAccess == null) {
            return Collections.emptyList();
        }

        // Get the roles array from realm_access
        Object rolesObj = realmAccess.get("roles");

        // If roles doesn't exist or is not a List, return empty collection
        if (!(rolesObj instanceof List)) {
            return Collections.emptyList();
        }

        // Cast to List and convert each role string to a SimpleGrantedAuthority
        List<String> roles = (List<String>) rolesObj;

        return roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}

