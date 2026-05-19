package com.college.erp.controller;

import com.college.erp.model.*;
import com.college.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ADMIN CONTROLLER
 * URL prefix: /admin/...
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private DepartmentRepository deptRepo;
    @Autowired private CourseRepository courseRepo;
    @Autowired private CollegeClassRepository classRepo;
    @Autowired private StudentRepository studentRepo;
    @Autowired private TeacherRepository teacherRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private AssignmentRepository assignRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    // ─── DASHBOARD ──────────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalStudents",  studentRepo.count());
        model.addAttribute("totalTeachers",  teacherRepo.count());
        model.addAttribute("totalCourses",   courseRepo.count());
        model.addAttribute("totalClasses",   classRepo.count());
        model.addAttribute("departments",    deptRepo.findAll());
        model.addAttribute("teachers",       teacherRepo.findAll());
        model.addAttribute("students",       studentRepo.findAll());
        model.addAttribute("assignments",    assignRepo.findAll());
        return "admin/dashboard";
    }

    // ─── ADD STUDENT ─────────────────────────────────────────────
    @GetMapping("/add-student")
    public String addStudentForm(Model model) {
        model.addAttribute("classes", classRepo.findAll());
        return "admin/add-student";
    }

    @PostMapping("/add-student")
    public String addStudent(@RequestParam String usn, @RequestParam String name,
                              @RequestParam String sex,  @RequestParam String dob,
                              @RequestParam String classId, @RequestParam String username) {
        User user = userRepo.save(new User(username, passwordEncoder.encode("student123"), Role.ROLE_STUDENT));
        CollegeClass cls = classRepo.findById(classId).orElseThrow();
        studentRepo.save(new Student(usn, name, sex, dob, cls, user));
        return "redirect:/admin/dashboard?studentAdded=true";
    }

    // ─── ADD TEACHER ─────────────────────────────────────────────
    @GetMapping("/add-teacher")
    public String addTeacherForm(Model model) {
        model.addAttribute("departments", deptRepo.findAll());
        return "admin/add-teacher";
    }

    @PostMapping("/add-teacher")
    public String addTeacher(@RequestParam String tid,  @RequestParam String name,
                              @RequestParam String sex,  @RequestParam String dob,
                              @RequestParam String deptId, @RequestParam String username) {
        User user = userRepo.save(new User(username, passwordEncoder.encode("teacher123"), Role.ROLE_TEACHER));
        Department dept = deptRepo.findById(deptId).orElseThrow();
        teacherRepo.save(new Teacher(tid, name, sex, dob, dept, user));
        return "redirect:/admin/dashboard?teacherAdded=true";
    }

    // ─── ASSIGN TEACHER ──────────────────────────────────────────
    @GetMapping("/assign")
    public String assignForm(Model model) {
        model.addAttribute("teachers", teacherRepo.findAll());
        model.addAttribute("courses",  courseRepo.findAll());
        model.addAttribute("classes",  classRepo.findAll());
        return "admin/assign";
    }

    @PostMapping("/assign")
    public String assign(@RequestParam String teacherId, @RequestParam String courseId,
                          @RequestParam String classId) {
        Teacher teacher = teacherRepo.findById(teacherId).orElseThrow();
        Course course   = courseRepo.findById(courseId).orElseThrow();
        CollegeClass cls = classRepo.findById(classId).orElseThrow();
        assignRepo.save(new Assignment(teacher, course, cls));
        return "redirect:/admin/dashboard?assigned=true";
    }
}
