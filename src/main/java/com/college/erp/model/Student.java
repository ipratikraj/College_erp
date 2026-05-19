package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * STUDENT MODEL
 * USN = University Seat Number (unique ID)
 */
@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
public class Student {

    @Id
    @Column(length = 20)
    private String usn;  // Primary Key: "1CS21001"

    @Column(nullable = false)
    private String name;  // "Rahul Sharma"

    private String sex;   // "Male" / "Female"

    private String dob;   // "2002-05-15"

    // Kaunsi class mein hai (e.g., CS3A)
    @ManyToOne
    @JoinColumn(name = "class_id")
    private CollegeClass collegeClass;

    // Login karne ke liye User account
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Student(String usn, String name, String sex, String dob,
                   CollegeClass collegeClass, User user) {
        this.usn = usn;
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.collegeClass = collegeClass;
        this.user = user;
    }
}
