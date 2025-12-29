package com.finalYearProject.queueManagement.Security;

import com.finalYearProject.queueManagement.services.BankManagerUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@Order(2)
public class BankManagerSecurityConfig {

        @Autowired
        private BankManagerUserDetailsService bankManagerUserDetailsService;

        @Autowired
        private PasswordEncoder passwordEncoder;

        @Bean
        public SecurityFilterChain bankManagerFilterChain(HttpSecurity http) throws Exception {
                DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
                authProvider.setUserDetailsService(bankManagerUserDetailsService);
                authProvider.setPasswordEncoder(passwordEncoder);

                http
                                .authenticationProvider(authProvider)
                                .securityMatcher("/bank-manager/**")
                                .authorizeHttpRequests(authorize -> authorize
                                                .requestMatchers("/bank-manager/bank_manager_login").permitAll()
                                                .requestMatchers("/bank-manager/pause-services",
                                                                "/bank-manager/services",
                                                                "/bank-manager/bank_manager/home",
                                                                "/bank-manager/manager/ratings",
                                                                "/bank-manager/ratings-feedback",
                                                                "/bank-manager/manager/feedbacks",
                                                                "/bank-manager/report", "/bank-manager/generate-report",
                                                                "/bank-manager/manager/statistics",
                                                                "/bank-manager/view-queue")
                                                .authenticated()
                                                .anyRequest().hasRole("BANK_MANAGER"))
                                .formLogin(form -> form
                                                .loginPage("/bank-manager/bank_manager_login")
                                                .loginProcessingUrl("/bank-manager/bank_manager_perform_login")
                                                .defaultSuccessUrl("/bank-manager/bank_manager/home", true)
                                                .failureUrl("/bank-manager/bank_manager_login?error=true")
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutUrl("/perform-logout")
                                                .logoutSuccessUrl("/")
                                                .permitAll());

                return http.build();
        }
}
