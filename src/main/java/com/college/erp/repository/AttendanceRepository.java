package com.college.erp.repository;

import com.college.erp.model.Attendance;
import com.college.erp.model.AttendanceSession;
import com.college.erp.model.Course;
import com.college.erp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentAndCourseOrderByDateAsc(Student student, Course course);
    long countByStudentAndCourseAndPresentTrue(Student student, Course course);
    long countByStudentAndCourse(Student student, Course course);
    List<Attendance> findBySession(AttendanceSession session);
    Optional<Attendance> findByStudentAndSession(Student student, AttendanceSession session);
}
