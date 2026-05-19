package com.college.erp.service;

import com.college.erp.model.*;
import com.college.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

/**
 * ATTENDANCE SERVICE
 * Business logic for attendance operations
 */
@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private AttendanceSessionRepository sessionRepository;

    @Autowired
    private StudentRepository studentRepository;

    // DTO class: Student ki attendance summary
    public static class AttendanceSummary {
        public Course course;
        public long attended;
        public long total;
        public double percentage;
        public long classesToAttend; // 75% ke liye kitni aur classes chahiye

        public AttendanceSummary(Course course, long attended, long total) {
            this.course = course;
            this.attended = attended;
            this.total = total;
            this.percentage = total == 0 ? 0 : Math.round((double) attended / total * 10000.0) / 100.0;
            long needed = (long) Math.ceil((0.75 * total - attended) / 0.25);
            this.classesToAttend = Math.max(0, needed);
        }
    }

    /**
     * Ek student ki saari courses ki attendance summary
     */
    public List<AttendanceSummary> getStudentAttendanceSummary(Student student) {
        List<AttendanceSummary> summaries = new ArrayList<>();
        CollegeClass cls = student.getCollegeClass();

        // Student ki class ke saare assignments (teacher+course combos)
        for (Assignment assignment : cls.getAssignments()) {
            Course course = assignment.getCourse();
            long attended = attendanceRepository.countByStudentAndCourseAndPresentTrue(student, course);
            long total = attendanceRepository.countByStudentAndCourse(student, course);
            summaries.add(new AttendanceSummary(course, attended, total));
        }
        return summaries;
    }

    /**
     * Ek student ek course ki detailed attendance (date-wise)
     */
    public List<Attendance> getStudentCourseAttendance(Student student, Course course) {
        return attendanceRepository.findByStudentAndCourseOrderByDateAsc(student, course);
    }

    /**
     * Teacher - ek session ki attendance save karo
     * studentAttendance: Map of USN -> "present"/"absent"
     */
    public void saveAttendance(AttendanceSession session, Map<String, String> studentAttendance) {
        Assignment assignment = session.getAssignment();
        Course course = assignment.getCourse();
        List<Student> students = studentRepository.findByCollegeClass(assignment.getCollegeClass());

        for (Student student : students) {
            String status = studentAttendance.getOrDefault(student.getUsn(), "absent");
            boolean present = "present".equals(status);

            // Already record hai? Update karo, nahi toh create karo
            Optional<Attendance> existing = attendanceRepository.findByStudentAndSession(student, session);
            if (existing.isPresent()) {
                Attendance att = existing.get();
                att.setPresent(present);
                attendanceRepository.save(att);
            } else {
                Attendance att = new Attendance(student, course, session, session.getDate(), present);
                attendanceRepository.save(att);
            }
        }
        // Session mark as taken
        session.setStatus(1);
        sessionRepository.save(session);
    }

    /**
     * Teacher - aaj ki new attendance session create karo
     */
    public AttendanceSession createSession(Assignment assignment, LocalDate date) {
        AttendanceSession session = new AttendanceSession(assignment, date);
        return sessionRepository.save(session);
    }

    /**
     * Teacher - ek session ke liye students ki attendance records
     */
    public List<Attendance> getSessionAttendance(AttendanceSession session) {
        return attendanceRepository.findBySession(session);
    }

    /**
     * Teacher - assignment ke saare sessions
     */
    public List<AttendanceSession> getSessionsForAssignment(Assignment assignment) {
        return sessionRepository.findByAssignmentOrderByDateDesc(assignment);
    }
}
