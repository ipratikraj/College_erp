package com.college.erp.config;

import com.college.erp.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SECURITY CONFIGURATION
 * 
 * Kaun kaun sa URL access kar sakta hai - yeh yahan define hota hai.
 * Django mein @login_required aur permissions ka kaam yeh karta hai.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt - password ko securely hash karta hai
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Yeh URLs bina login ke accessible hain
                .requestMatchers("/login", "/css/**", "/js/**", "/h2-console/**").permitAll()

                // Sirf Admin jaayega
                .requestMatchers("/admin/**").hasRole("ADMIN")

                // Sirf Teacher jaayega
                .requestMatchers("/teacher/**").hasRole("TEACHER")

                // Sirf Student jaayega
                .requestMatchers("/student/**").hasRole("STUDENT")

                // Baaki sab ke liye login required
                .anyRequest().authenticated()
            )

            // Custom Login Page
            .formLogin(form -> form
                .loginPage("/login")              // Hamara custom login page
                .loginProcessingUrl("/login")     // Form submit kahan jaata hai
                .successHandler((req, res, auth) -> {
                    // Role ke hisaab se redirect karo after login
                    String role = auth.getAuthorities().iterator().next().getAuthority();
                    if ("ROLE_ADMIN".equals(role))        res.sendRedirect("/admin/dashboard");
                    else if ("ROLE_TEACHER".equals(role)) res.sendRedirect("/teacher/dashboard");
                    else                                   res.sendRedirect("/student/dashboard");
                })
                .failureUrl("/login?error=true")
                .permitAll()
            )

            // Logout
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )

            // H2 Console ke liye (dev only)
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            );

        return http.build();
    }
}
