package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MARKS MODEL
 * 
 * Ek student ke ek course ke ek test ke marks
 * e.g., Rahul → DBMS → Internal Test 1 → 18/20
 */
@Entity
@Table(name = "marks")
@Data
@NoArgsConstructor
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_usn")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Test ka naam
    @Column(nullable = false)
    private String testName;  // "Internal Test 1", "Semester End Exam" etc.

    @Column(nullable = false)
    private int marksObtained = 0;

    // Max marks test ke type pe depend karta hai
    public int getMaxMarks() {
        if (testName.equals("Semester End Exam")) return 100;
        return 20;  // Internal tests aur Events ke liye
    }

    public Marks(Student student, Course course, String testName, int marksObtained) {
        this.student = student;
        this.course = course;
        this.testName = testName;
        this.marksObtained = marksObtained;
    }
}
