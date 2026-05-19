package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

/**
 * ATTENDANCE MODEL
 * 
 * Ek student ki ek specific session mein attendance
 * e.g., Rahul → DBMS → 15-Jan-2024 → PRESENT
 */
@Entity
@Table(name = "attendance")
@Data
@NoArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_usn")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private AttendanceSession session;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private boolean present;  // true = present, false = absent

    public Attendance(Student student, Course course, AttendanceSession session,
                      LocalDate date, boolean present) {
        this.student = student;
        this.course = course;
        this.session = session;
        this.date = date;
        this.present = present;
    }
}
