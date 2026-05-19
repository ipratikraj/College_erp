package com.college.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MAIN CLASS - Yahan se poora application start hota hai
 * Django mein manage.py runserver jaisa hai yeh
 */
@SpringBootApplication  // Spring Boot ko batata hai ki yeh main application class hai
public class CollegeErpApplication {

    public static void main(String[] args) {
        // Application start karo
        SpringApplication.run(CollegeErpApplication.class, args);
        System.out.println("\n✅ College ERP Started!");
        System.out.println("🌐 Open: http://localhost:8080");
        System.out.println("🗄️  DB Console: http://localhost:8080/h2-console");
        System.out.println("\n📋 Login Credentials:");
        System.out.println("   Admin    → admin / admin123");
        System.out.println("   Teacher  → teacher1 / teacher123");
        System.out.println("   Student  → student1 / student123\n");
    }
}
