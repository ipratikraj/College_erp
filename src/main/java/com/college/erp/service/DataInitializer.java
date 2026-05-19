package com.college.erp.service;

import com.college.erp.model.*;
import com.college.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * DATA INITIALIZER
 * App start hone pe sample data daalta hai
 * Django mein data.json ya fixtures jaisa hai yeh
 */
@Component
public class DataInitializer implements ApplicationRunner {

    @Autowired UserRepository userRepo;
    @Autowired DepartmentRepository deptRepo;
    @Autowired CourseRepository courseRepo;
    @Autowired CollegeClassRepository classRepo;
    @Autowired StudentRepository studentRepo;
    @Autowired TeacherRepository teacherRepo;
    @Autowired AssignmentRepository assignRepo;
    @Autowired AttendanceSessionRepository sessionRepo;
    @Autowired AttendanceRepository attendanceRepo;
    @Autowired MarksRepository marksRepo;
    @Autowired PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        // Agar already data hai toh dobara mat daalo
        if (userRepo.count() > 0) return;

        // ---- 1. DEPARTMENTS ----
        Department cs = deptRepo.save(new Department("CS", "Computer Science"));
        Department ec = deptRepo.save(new Department("EC", "Electronics"));

        // ---- 2. COURSES ----
        Course dbms = courseRepo.save(new Course("CS301", "Database Management Systems", "DBMS", cs));
        Course ds   = courseRepo.save(new Course("CS302", "Data Structures", "DS", cs));
        Course os   = courseRepo.save(new Course("CS303", "Operating Systems", "OS", cs));

        // ---- 3. CLASSES ----
        CollegeClass cs3a = classRepo.save(new CollegeClass("CS3A", cs, "A", 3));

        // ---- 4. USERS ----
        // Admin
        userRepo.save(new User("admin", passwordEncoder.encode("admin123"), Role.ROLE_ADMIN));

        // Teachers
        User t1User = userRepo.save(new User("teacher1", passwordEncoder.encode("teacher123"), Role.ROLE_TEACHER));
        User t2User = userRepo.save(new User("teacher2", passwordEncoder.encode("teacher123"), Role.ROLE_TEACHER));

        // Students
        User s1User = userRepo.save(new User("student1", passwordEncoder.encode("student123"), Role.ROLE_STUDENT));
        User s2User = userRepo.save(new User("student2", passwordEncoder.encode("student123"), Role.ROLE_STUDENT));
        User s3User = userRepo.save(new User("student3", passwordEncoder.encode("student123"), Role.ROLE_STUDENT));

        // ---- 5. TEACHERS ----
        Teacher t1 = teacherRepo.save(new Teacher("T001", "Priya Sharma", "Female", "1985-03-12", cs, t1User));
        Teacher t2 = teacherRepo.save(new Teacher("T002", "Ravi Kumar", "Male", "1980-07-22", cs, t2User));

        // ---- 6. STUDENTS ----
        Student s1 = studentRepo.save(new Student("1CS21001", "Rahul Gupta",  "Male",   "2002-05-10", cs3a, s1User));
        Student s2 = studentRepo.save(new Student("1CS21002", "Sneha Reddy",  "Female", "2002-08-21", cs3a, s2User));
        Student s3 = studentRepo.save(new Student("1CS21003", "Arjun Mehta",  "Male",   "2003-01-15", cs3a, s3User));

        // ---- 7. ASSIGNMENTS (Teacher → Course → Class) ----
        Assignment a1 = assignRepo.save(new Assignment(t1, dbms, cs3a)); // Priya → DBMS → CS3A
        Assignment a2 = assignRepo.save(new Assignment(t2, ds,   cs3a)); // Ravi  → DS   → CS3A
        Assignment a3 = assignRepo.save(new Assignment(t1, os,   cs3a)); // Priya → OS   → CS3A

        // ---- 8. ATTENDANCE SESSIONS ----
        AttendanceSession sess1 = sessionRepo.save(new AttendanceSession(a1, LocalDate.of(2024, 1, 15)));
        AttendanceSession sess2 = sessionRepo.save(new AttendanceSession(a1, LocalDate.of(2024, 1, 17)));
        AttendanceSession sess3 = sessionRepo.save(new AttendanceSession(a1, LocalDate.of(2024, 1, 19)));
        sess1.setStatus(1); sess2.setStatus(1); sess3.setStatus(1);
        sessionRepo.save(sess1); sessionRepo.save(sess2); sessionRepo.save(sess3);

        // ---- 9. ATTENDANCE RECORDS ----
        // Rahul: 3/3, Sneha: 2/3, Arjun: 1/3
        attendanceRepo.save(new Attendance(s1, dbms, sess1, sess1.getDate(), true));
        attendanceRepo.save(new Attendance(s2, dbms, sess1, sess1.getDate(), true));
        attendanceRepo.save(new Attendance(s3, dbms, sess1, sess1.getDate(), false));

        attendanceRepo.save(new Attendance(s1, dbms, sess2, sess2.getDate(), true));
        attendanceRepo.save(new Attendance(s2, dbms, sess2, sess2.getDate(), false));
        attendanceRepo.save(new Attendance(s3, dbms, sess2, sess2.getDate(), false));

        attendanceRepo.save(new Attendance(s1, dbms, sess3, sess3.getDate(), true));
        attendanceRepo.save(new Attendance(s2, dbms, sess3, sess3.getDate(), true));
        attendanceRepo.save(new Attendance(s3, dbms, sess3, sess3.getDate(), true));

        // ---- 10. MARKS ----
        marksRepo.save(new Marks(s1, dbms, "Internal Test 1", 18));
        marksRepo.save(new Marks(s1, dbms, "Internal Test 2", 15));
        marksRepo.save(new Marks(s1, dbms, "Internal Test 3", 17));
        marksRepo.save(new Marks(s1, dbms, "Event 1", 12));
        marksRepo.save(new Marks(s1, dbms, "Event 2", 14));

        marksRepo.save(new Marks(s2, dbms, "Internal Test 1", 12));
        marksRepo.save(new Marks(s2, dbms, "Internal Test 2", 14));
        marksRepo.save(new Marks(s2, dbms, "Event 1", 10));

        System.out.println("✅ Sample data loaded successfully!");
    }
}
