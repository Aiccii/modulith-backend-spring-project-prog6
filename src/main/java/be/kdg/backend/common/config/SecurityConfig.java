package be.kdg.backend.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;


@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {



    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .cors(Customizer.withDefaults())
                .authorizeHttpRequests((authorize) -> authorize
                        // Public endpoints - no authentication required
                        .requestMatchers("/auth/signin").permitAll()
                        .requestMatchers("/auth/logout").permitAll()
                        .requestMatchers("/api/test/unsecured").permitAll()

                        // Owner registration - public (creates both Keycloak user and database entity)
                        .requestMatchers("/create-owner").permitAll()

                        // Customer registration (guest checkout support)
                        .requestMatchers("/customer").permitAll()

                        // Order tracking (guest checkout - public tracking token)
                        .requestMatchers("/orders/track/**").permitAll()

                        // Basket validation (guest checkout)
                        .requestMatchers("/basket/validate").permitAll()

                        // Basket endpoints (guest checkout - session-based)
                        .requestMatchers("/api/basket/**").permitAll()

                        // Public restaurant browsing
                        .requestMatchers("/restaurants").permitAll()
                        .requestMatchers("/restaurants/*").permitAll()
                        .requestMatchers("/restaurants/*/status").permitAll()
                        .requestMatchers("/restaurants/*/dishes").permitAll()

                        // Public dish browsing
                        .requestMatchers("/dishes/**").permitAll()
                        .requestMatchers("/all-dishes").permitAll()
                        .requestMatchers("/draft-dishes/**").permitAll()
                        .requestMatchers("/all-draft-dishes").permitAll()

                        // Public price range data (Story 26 - price range evolution graphs)
                        .requestMatchers("/api/price-ranges/history/**").permitAll()
                        .requestMatchers("/api/price-ranges/criteria").permitAll()

                        // Admin-only endpoints
                        .requestMatchers("/api/test/admin").hasAuthority("admin")
                        .requestMatchers("/api/price-ranges/history/*/recalculate").hasAuthority("admin")

                        // Owner-only endpoints
                        .requestMatchers("/api/test/owner").hasAuthority("owner")
                        .requestMatchers("/owner/restaurant-id").hasAuthority("owner")
                        .requestMatchers("/create-dish").hasAuthority("owner")
                        .requestMatchers("/dishes/*/publish").hasAuthority("owner")
                        .requestMatchers("/dishes/*/unpublish").hasAuthority("owner")
                        .requestMatchers("/dishes/*/out-of-stock").hasAuthority("owner")
                        .requestMatchers("/dishes/schedule-visibility-change").hasAuthority("owner")
                        .requestMatchers("/create-draft-dish").hasAuthority("owner")
                        .requestMatchers("/drafts/*/edit-draft").hasAuthority("owner")
                        .requestMatchers("/draft-dishes/*/publish").hasAuthority("owner")
                        .requestMatchers("/create-restaurant").hasAuthority("owner")
                        .requestMatchers("/apply-pending-changes").hasAuthority("owner")
                        .requestMatchers("/restaurants/*/manually-open").hasAuthority("owner")
                        .requestMatchers("/restaurants/*/manually-close").hasAuthority("owner")
                        .requestMatchers("/restaurants/*/clear-manual-override").hasAuthority("owner")
                        .requestMatchers("/order/*/accept").hasAuthority("owner")
                        .requestMatchers("/order/*/reject").hasAuthority("owner")
                        .requestMatchers("/order/*/ready").hasAuthority("owner")


                        // Customer-only endpoints
                        .requestMatchers("/api/test/customer").hasAuthority("customer")
                        .requestMatchers("/create-order").hasAuthority("customer")
                        .requestMatchers("/customer/**").hasAuthority("customer")

                        // Order deletion - both owner and customer can delete
                        .requestMatchers("/order/**").hasAnyAuthority("owner", "customer")

                        // Authenticated endpoints (any authenticated user)
                        .requestMatchers("/api/test/secured").authenticated()

                        // All other endpoints require authentication
                        .anyRequest().authenticated()
                ).sessionManagement(mgmt -> mgmt.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .oauth2ResourceServer(rs -> rs.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(new KeycloakRealmRoleConverter());
        return jwtConverter;
    }
}




