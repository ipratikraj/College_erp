package com.college.erp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

/**
 * ATTENDANCE SESSION MODEL
 * 
 * Ek particular date pe ek class ka ek lecture session
 * e.g., DBMS class on 15-Jan-2024 for CS3A
 * 
 * status:
 *   0 = pending (abhi attendance nahi li)
 *   1 = taken (attendance le li)
 *   2 = cancelled (class cancel hui)
 */
@Entity
@Table(name = "attendance_sessions")
@Data
@NoArgsConstructor
public class AttendanceSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @Column(nullable = false)
    private LocalDate date;  // 2024-01-15

    @Column(nullable = false)
    private int status = 0;  // 0=pending, 1=taken, 2=cancelled

    // Is session ke saare students ki attendance records
    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL)
    private List<Attendance> attendanceRecords;

    public AttendanceSession(Assignment assignment, LocalDate date) {
        this.assignment = assignment;
        this.date = date;
        this.status = 0;
    }
}
