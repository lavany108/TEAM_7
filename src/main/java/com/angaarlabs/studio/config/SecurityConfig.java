package com.angaarlabs.studio.config;

import com.angaarlabs.studio.repository.AdminRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(a -> a.requestMatchers("/admin/login", "/css/**", "/js/**").permitAll()
                .requestMatchers("/admin/**", "/api/admin/**").hasRole("ADMIN").anyRequest().permitAll())
            .formLogin(f -> f.loginPage("/admin/login").loginProcessingUrl("/admin/login").defaultSuccessUrl("/admin", true).permitAll())
            .logout(l -> l.logoutUrl("/admin/logout").logoutSuccessUrl("/"))
            .build();
    }

    @Bean UserDetailsService users(AdminRepository admins) {
        return username -> admins.findByUsername(username)
            .map(admin -> User.withUsername(admin.getUsername()).password(admin.getPasswordHash())
                .roles(admin.getRole()).disabled(!admin.isEnabled()).build())
            .orElseThrow(() -> new UsernameNotFoundException("Admin account not found"));
    }

    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
}
