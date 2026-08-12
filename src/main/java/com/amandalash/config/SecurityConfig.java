package com.amandalash.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Uso solo: existe apenas um usuario (a Amanda), sem cadastro publico e
 * sem perfis de acesso. Login simples via formulario + Spring Security.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${amanda.security.username}")
    private String username;

    /** Hash BCrypt da senha (nunca a senha em texto puro). */
    @Value("${amanda.security.password-hash}")
    private String passwordHash;

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails amanda = User.withUsername(username)
                .password(passwordHash)
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(amanda);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/js/**", "/webjars/**", "/img/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/dashboard", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );
            // CSRF permanece ativo (padrao) - os formularios das telas ja enviam o token.
        return http.build();
    }
}
