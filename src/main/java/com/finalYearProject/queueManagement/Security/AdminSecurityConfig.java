package com.finalYearProject.queueManagement.Security;

import com.finalYearProject.queueManagement.services.AdminUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Order(1)
public class AdminSecurityConfig {

        @Autowired
        private AdminUserDetailsService adminUserDetailsService;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Bean
        public SecurityFilterChain adminFilterChain(HttpSecurity http) throws Exception {
                http
                                .securityMatcher("/admin/**")
                                .authenticationProvider(adminAuthenticationProvider())
                                .authorizeHttpRequests(authorize -> authorize
                                                .requestMatchers("/static/**", "/images/**", "/favicon.ico",
                                                                "/admin_signup",
                                                                "/templates/1680506194279.ico", "/feedback",
                                                                "/admin/ratings-feedbacks")
                                                .permitAll()
                                                .requestMatchers("/admin/system_admin/home", "/admin/pause/services",
                                                                "/admin/statistics", "/admin/admin_read_feedbacks",
                                                                "/admin/admin_view_ratings",
                                                                "/admin/bank_manager_signup",
                                                                "/admin/bkbranch_services",
                                                                "/admin/Registerbranches", "/admin/sendEmailsForm",
                                                                "/admin/report")
                                                .authenticated()
                                                .anyRequest().hasRole("ADMIN"))
                                .formLogin(form -> form
                                                .loginPage("/admin/admin_login")
                                                .loginProcessingUrl("/admin/admin_perform_login")
                                                .defaultSuccessUrl("/admin/system_admin/home", true)
                                                .failureUrl("/admin/admin_login?error=true")
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutUrl("/perform-logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll());

                return http.build();
        }

        @Bean
        public AuthenticationProvider adminAuthenticationProvider() {
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
                provider.setUserDetailsService(adminUserDetailsService);
                provider.setPasswordEncoder(passwordEncoder);
                return provider;
        }
}
