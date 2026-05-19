package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * DEPARTMENT MODEL
 * e.g., Computer Science, Electronics, Mechanical
 */
@Entity
@Table(name = "departments")
@Data
@NoArgsConstructor
public class Department {

    @Id
    @Column(length = 20)
    private String id;  // e.g., "CS", "EC", "ME"

    @Column(nullable = false)
    private String name;  // e.g., "Computer Science"

    // Ek department ke multiple courses ho sakte hain
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Course> courses;

    public Department(String id, String name) {
        this.id = id;
        this.name = name;
    }
}
