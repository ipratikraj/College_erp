package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * COURSE MODEL
 * e.g., Data Structures, DBMS, Operating Systems
 */
@Entity
@Table(name = "courses")
@Data
@NoArgsConstructor
public class Course {

    @Id
    @Column(length = 20)
    private String id;  // e.g., "CS301"

    @Column(nullable = false)
    private String name;  // "Data Structures"

    @Column(nullable = false)
    private String shortname;  // "DS"

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    public Course(String id, String name, String shortname, Department department) {
        this.id = id;
        this.name = name;
        this.shortname = shortname;
        this.department = department;
    }
}
