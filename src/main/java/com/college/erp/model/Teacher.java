package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * TEACHER MODEL
 */
@Entity
@Table(name = "teachers")
@Data
@NoArgsConstructor
public class Teacher {

    @Id
    @Column(length = 20)
    private String id;  // Employee ID: "T001"

    @Column(nullable = false)
    private String name;

    private String sex;

    private String dob;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Teacher ke saare teaching assignments
    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL)
    private List<Assignment> assignments;

    public Teacher(String id, String name, String sex, String dob,
                   Department department, User user) {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.dob = dob;
        this.department = department;
        this.user = user;
    }
}
