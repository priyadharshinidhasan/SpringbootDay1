package com.example.demoSecurity.configure;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfToken;

@Configuration
@EnableWebSecurity

public class StudentConfiguration {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        return http.csrf(customize->customize.disable())
                .authorizeHttpRequests(request->
                        request.anyRequest().authenticated())
//        http.formLogin(Customizer.withDefaults());// for browser login
                .httpBasic(Customizer.withDefaults())// for postman login
                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();

    }
}