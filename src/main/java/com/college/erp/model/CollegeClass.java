package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * CLASS MODEL (CollegeClass kyunki Java mein "Class" reserved keyword hai)
 * e.g., CS - Semester 3 - Section A
 */
@Entity
@Table(name = "classes")
@Data
@NoArgsConstructor
public class CollegeClass {

    @Id
    @Column(length = 30)
    private String id;  // e.g., "CS3A"

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;

    @Column(nullable = false)
    private String section;  // "A", "B", "C"

    @Column(nullable = false)
    private int semester;  // 1 to 8

    // Ek class ke multiple students hote hain
    @OneToMany(mappedBy = "collegeClass", cascade = CascadeType.ALL)
    private List<Student> students;

    // Ek class ke multiple assignments hote hain (teacher+course combinations)
    @OneToMany(mappedBy = "collegeClass", cascade = CascadeType.ALL)
    private List<Assignment> assignments;

    public CollegeClass(String id, Department department, String section, int semester) {
        this.id = id;
        this.department = department;
        this.section = section;
        this.semester = semester;
    }

    // Display ke liye: "Computer Science : 3 A"
    public String getDisplayName() {
        return department.getName() + " : Sem " + semester + " - " + section;
    }
}
