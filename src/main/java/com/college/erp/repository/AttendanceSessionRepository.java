package com.college.erp.repository;

import com.college.erp.model.Assignment;
import com.college.erp.model.AttendanceSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AttendanceSessionRepository extends JpaRepository<AttendanceSession, Long> {
    List<AttendanceSession> findByAssignmentOrderByDateDesc(Assignment assignment);
}
