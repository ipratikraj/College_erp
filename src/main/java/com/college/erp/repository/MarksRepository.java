package com.college.erp.repository;

import com.college.erp.model.Course;
import com.college.erp.model.Marks;
import com.college.erp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudentAndCourse(Student student, Course course);
    Optional<Marks> findByStudentAndCourseAndTestName(Student student, Course course, String testName);
    List<Marks> findByCourseAndTestName(Course course, String testName);
    List<Marks> findByStudent(Student student);
}
