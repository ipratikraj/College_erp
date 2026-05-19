package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * ASSIGNMENT MODEL
 * 
 * "Kaun teacher, kaun subject, kaun class ko padhata hai"
 * e.g., Teacher Priya → DBMS → CS3A
 * 
 * Django mein isko "Assign" kehte the
 */
@Entity
@Table(name = "assignments",
       uniqueConstraints = @UniqueConstraint(columnNames = {"teacher_id", "course_id", "class_id"}))
@Data
@NoArgsConstructor
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    private CollegeClass collegeClass;

    // Is assignment ke liye saare attendance sessions
    @OneToMany(mappedBy = "assignment", cascade = CascadeType.ALL)
    private List<AttendanceSession> attendanceSessions;

    public Assignment(Teacher teacher, Course course, CollegeClass collegeClass) {
        this.teacher = teacher;
        this.course = course;
        this.collegeClass = collegeClass;
    }
}
