package com.college.erp.repository;

import com.college.erp.model.CollegeClass;
import com.college.erp.model.Student;
import com.college.erp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    Optional<Student> findByUser(User user);
    List<Student> findByCollegeClass(CollegeClass collegeClass);
}
