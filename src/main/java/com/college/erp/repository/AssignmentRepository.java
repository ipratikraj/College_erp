package com.college.erp.repository;

import com.college.erp.model.Assignment;
import com.college.erp.model.CollegeClass;
import com.college.erp.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByCollegeClass(CollegeClass collegeClass);
    List<Assignment> findByTeacher(Teacher teacher);
}
