package com.shop.order.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterchain(HttpSecurity http) throws Exception {
        http
         
            .authorizeRequests(requests -> 
                requests
                    .requestMatchers("/customer/menu").permitAll()
                    .requestMatchers("/customer/home","/mail").permitAll()
            )
            .formLogin(form ->
            	form.loginPage("/customer/login") // custom login page 
            		)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
