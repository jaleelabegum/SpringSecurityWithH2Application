package com.example.SpringSecurityWithH2.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.web.server.ServerHttpSecurity.http;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration  {

  @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails user = User.withUsername("user")
                .password(encoder.encode("user123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    // 2. Define password encoder (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }



    // 3️⃣ Security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF for APIs and H2 console
                .csrf(csrf -> csrf.disable())

                // Allow H2 console to be displayed in iframe
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                // Authorization rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll() // H2 console
                        .requestMatchers(HttpMethod.GET, "/allProducts").permitAll()
                        .requestMatchers(HttpMethod.GET, "/allProducts/{productId}")
                        .hasRole("USER")
                        .requestMatchers(HttpMethod.POST, "/saveProducts")
                        .hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/deleteAllProducts")
                        .hasAnyRole("ADMIN","USER")
                        .requestMatchers(HttpMethod.DELETE, "/deleteProduct/{productId}")
                        .hasRole("ADMIN")
                        .anyRequest().authenticated()
                  );
                 http.httpBasic(Customizer.withDefaults()); // important line.
                //.httpBasic();

        // Enable form login for H2 console browser access
        //.formLogin()
        //.and()
        // Enable HTTP Basic for REST clients like Postman
        //http();
        return http.build();
    }




}
