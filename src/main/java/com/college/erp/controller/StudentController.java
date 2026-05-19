package com.college.erp.controller;

import com.college.erp.model.*;
import com.college.erp.repository.*;
import com.college.erp.service.AttendanceService;
import com.college.erp.service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * STUDENT CONTROLLER
 * All pages that students can access
 * URL prefix: /student/...
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired private StudentRepository studentRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private AttendanceService attendanceService;
    @Autowired private MarksService marksService;
    @Autowired private AssignmentRepository assignRepo;
    @Autowired private CourseRepository courseRepo;

    // Currently logged-in user se Student object nikalna
    private Student getCurrentStudent(UserDetails userDetails) {
        User user = userRepo.findByUsername(userDetails.getUsername()).orElseThrow();
        return studentRepo.findByUser(user).orElseThrow();
    }

    // ─── DASHBOARD ──────────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails ud, Model model) {
        Student student = getCurrentStudent(ud);
        model.addAttribute("student", student);
        model.addAttribute("attendanceSummary", attendanceService.getStudentAttendanceSummary(student));
        return "student/dashboard"; // → templates/student/dashboard.html
    }

    // ─── ATTENDANCE ──────────────────────────────────────────────
    @GetMapping("/attendance")
    public String attendance(@AuthenticationPrincipal UserDetails ud, Model model) {
        Student student = getCurrentStudent(ud);
        model.addAttribute("student", student);
        model.addAttribute("summaries", attendanceService.getStudentAttendanceSummary(student));
        return "student/attendance";
    }

    @GetMapping("/attendance/{courseId}")
    public String attendanceDetail(@PathVariable String courseId,
                                   @AuthenticationPrincipal UserDetails ud, Model model) {
        Student student = getCurrentStudent(ud);
        Course course = courseRepo.findById(courseId).orElseThrow();
        List<Attendance> records = attendanceService.getStudentCourseAttendance(student, course);
        long present = records.stream().filter(Attendance::isPresent).count();

        model.addAttribute("student", student);
        model.addAttribute("course", course);
        model.addAttribute("records", records);
        model.addAttribute("present", present);
        model.addAttribute("total", records.size());
        model.addAttribute("percentage", records.isEmpty() ? 0 :
                Math.round((double) present / records.size() * 10000.0) / 100.0);
        return "student/attendance-detail";
    }

    // ─── MARKS ───────────────────────────────────────────────────
    @GetMapping("/marks")
    public String marks(@AuthenticationPrincipal UserDetails ud, Model model) {
        Student student = getCurrentStudent(ud);
        CollegeClass cls = student.getCollegeClass();
        List<Assignment> assignments = assignRepo.findByCollegeClass(cls);

        List<Map<String, Object>> courseMarksList = new ArrayList<>();
        for (Assignment a : assignments) {
            Course course = a.getCourse();
            Map<String, Integer> marks = marksService.getMarksForCourse(student, course);
            int cie = marksService.calculateCIE(marks);

            Map<String, Object> entry = new LinkedHashMap<>();
            entry.put("course", course);
            entry.put("marks", marks);
            entry.put("cie", cie);
            courseMarksList.add(entry);
        }

        model.addAttribute("student", student);
        model.addAttribute("courseMarksList", courseMarksList);
        model.addAttribute("testNames", MarksService.TEST_NAMES);
        return "student/marks";
    }
}
