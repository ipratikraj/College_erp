package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * USER MODEL
 * 
 * Django mein AbstractUser tha, yahan User entity hai.
 * Har student aur teacher ka ek User account hoga.
 * 
 * @Entity  = yeh class database table banega
 * @Data    = Lombok: getter, setter, toString automatically banata hai
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment ID
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;  // BCrypt se encrypted rahega

    @Enumerated(EnumType.STRING)  // Database mein "STUDENT", "TEACHER", "ADMIN" string store hoga
    @Column(nullable = false)
    private Role role;

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
}
