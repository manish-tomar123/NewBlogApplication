package com.blogApplication.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF
                .cors(cors -> {}) 
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                        "/api/public/**",
                        "/api/posts/**",
                         "/api/posts",
                         "/api/posts/{postId}",
                         "/api/user/{userId}/category/{categoryId}/posts",
                         "/api/user/{userId}/posts",
                         "/api/categories/{categoryId}",
                         "/api/categories/{categoryId}/posts",
                        "/api/categories/",
                        "/api/categories/**",
                        "/api/users/",
                        "/api/post/{postId}/comments",
                        "/api/comments/{commentId}",
                        "/api/comments/").permitAll()
                        .anyRequest().authenticated()
                )
                .httpBasic(customizer -> {}); 

        return http.build();
    }


    
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://127.0.0.1:5500", "http://localhost:5500")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }

}
