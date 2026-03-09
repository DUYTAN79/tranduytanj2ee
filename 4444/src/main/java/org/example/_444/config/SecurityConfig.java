package org.example._444.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth->auth
                        .requestMatchers("/register","/login","/css/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(login->login
                        .defaultSuccessUrl("/home",true)
                        .permitAll()
                )
                .logout(logout->logout.logoutSuccessUrl("/login"));

        return http.build();
    }
}