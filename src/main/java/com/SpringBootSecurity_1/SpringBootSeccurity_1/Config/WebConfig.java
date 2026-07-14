package com.SpringBootSecurity_1.SpringBootSeccurity_1.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests( auth -> auth.requestMatchers("/employee/add").permitAll()
                        .requestMatchers("/employee/all").hasAnyRole("EMPLOYEE", "ADMIN")
                        .requestMatchers("/employee/get/**").hasAnyRole("EMPLOYEE", "ADMIN")
                        .requestMatchers("/employee/update/**").hasAnyRole("EMPLOYEE", "ADMIN")
                        .requestMatchers("/employee/delete/**").hasAnyRole("EMPLOYEE", "ADMIN")
                        .anyRequest().denyAll()
                )
                        .httpBasic(Customizer.withDefaults());
        return http.build();
}

@Bean
public PasswordEncoder encoder() {
    return new BCryptPasswordEncoder();
}
}


