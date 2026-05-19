package com.college.erp.service;

import com.college.erp.model.User;
import com.college.erp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * CUSTOM USER DETAILS SERVICE
 * 
 * Spring Security ko batata hai ki user ka data kahan se aayega
 * Jab login hota hai, yeh class database se user dhundhta hai
 * 
 * Django mein automatically handle hota tha, yahan manually likhna padta hai
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Username se user dhundho - Spring Security is method ko automatically call karta hai
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Database se user dhundho
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Spring Security ka User object banao (hamara model nahi, Spring ka built-in)
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                // Role assign karo (e.g., "ROLE_STUDENT")
                Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name()))
        );
    }
}
