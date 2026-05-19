package com.college.erp.repository;

import com.college.erp.model.CollegeClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollegeClassRepository extends JpaRepository<CollegeClass, String> {}
