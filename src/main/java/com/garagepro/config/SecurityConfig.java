package com.garagepro.config;

import com.garagepro.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
public AuthenticationProvider authenticationProvider(
        CustomUserDetailsService userDetailsService,
        PasswordEncoder passwordEncoder) {

    DaoAuthenticationProvider provider =
            new DaoAuthenticationProvider(userDetailsService);

    provider.setPasswordEncoder(passwordEncoder);

    return provider;
}

    @Bean
public SecurityFilterChain securityFilterChain(
        HttpSecurity http,
        AuthenticationProvider authenticationProvider)
        throws Exception {

    http
        .authenticationProvider(authenticationProvider)

        .authorizeHttpRequests(auth -> auth
            .requestMatchers(
                "/",
                "/login",
                "/register",
                "/saveCustomer",
                "/admin/login",
                "/admin/login/**",
                "/admin/dashboard",
                "/css/**",
                "/js/**",
                "/images/**"
            ).permitAll()
            .anyRequest().permitAll()   //  IMPORTANT FIX
        )

        .formLogin(form -> form
            .loginPage("/login")
            .loginProcessingUrl("/login")
            .defaultSuccessUrl("/dashboard", true)
            .failureUrl("/login?error")
        )

        .csrf(csrf -> csrf.disable());

    return http.build();
}
}