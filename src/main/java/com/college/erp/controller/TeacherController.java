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

import java.time.LocalDate;
import java.util.*;

/**
 * TEACHER CONTROLLER
 * URL prefix: /teacher/...
 */
@Controller
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired private TeacherRepository teacherRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private StudentRepository studentRepo;
    @Autowired private AssignmentRepository assignRepo;
    @Autowired private AttendanceSessionRepository sessionRepo;
    @Autowired private AttendanceService attendanceService;
    @Autowired private MarksService marksService;

    private Teacher getCurrentTeacher(UserDetails ud) {
        User user = userRepo.findByUsername(ud.getUsername()).orElseThrow();
        return teacherRepo.findByUser(user).orElseThrow();
    }

    // ─── DASHBOARD ──────────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails ud, Model model) {
        Teacher teacher = getCurrentTeacher(ud);
        List<Assignment> assignments = assignRepo.findByTeacher(teacher);
        model.addAttribute("teacher", teacher);
        model.addAttribute("assignments", assignments);
        return "teacher/dashboard";
    }

    // ─── ATTENDANCE - Select session ─────────────────────────────
    @GetMapping("/attendance/{assignId}")
    public String attendanceSessions(@PathVariable Long assignId,
                                      @AuthenticationPrincipal UserDetails ud, Model model) {
        Teacher teacher = getCurrentTeacher(ud);
        Assignment assignment = assignRepo.findById(assignId).orElseThrow();
        List<AttendanceSession> sessions = attendanceService.getSessionsForAssignment(assignment);

        model.addAttribute("teacher", teacher);
        model.addAttribute("assignment", assignment);
        model.addAttribute("sessions", sessions);
        model.addAttribute("today", LocalDate.now());
        return "teacher/attendance-sessions";
    }

    // ─── ATTENDANCE - New session (today) ────────────────────────
    @PostMapping("/attendance/{assignId}/new")
    public String newSession(@PathVariable Long assignId,
                              @AuthenticationPrincipal UserDetails ud) {
        Assignment assignment = assignRepo.findById(assignId).orElseThrow();
        AttendanceSession session = attendanceService.createSession(assignment, LocalDate.now());
        return "redirect:/teacher/attendance/" + assignId + "/take/" + session.getId();
    }

    // ─── ATTENDANCE - Take attendance form ───────────────────────
    @GetMapping("/attendance/{assignId}/take/{sessionId}")
    public String takeAttendance(@PathVariable Long assignId,
                                  @PathVariable Long sessionId,
                                  @AuthenticationPrincipal UserDetails ud, Model model) {
        Teacher teacher = getCurrentTeacher(ud);
        Assignment assignment = assignRepo.findById(assignId).orElseThrow();
        AttendanceSession session = sessionRepo.findById(sessionId).orElseThrow();
        List<Student> students = studentRepo.findByCollegeClass(assignment.getCollegeClass());

        // Agar already attendance li hai toh existing records dikhao
        Map<String, Boolean> existing = new HashMap<>();
        for (Attendance att : attendanceService.getSessionAttendance(session)) {
            existing.put(att.getStudent().getUsn(), att.isPresent());
        }

        model.addAttribute("teacher", teacher);
        model.addAttribute("assignment", assignment);
        model.addAttribute("session", session);
        model.addAttribute("students", students);
        model.addAttribute("existing", existing);
        return "teacher/take-attendance";
    }

    // ─── ATTENDANCE - Save attendance ────────────────────────────
    @PostMapping("/attendance/{assignId}/take/{sessionId}")
    public String saveAttendance(@PathVariable Long assignId,
                                  @PathVariable Long sessionId,
                                  @RequestParam Map<String, String> params,
                                  @AuthenticationPrincipal UserDetails ud) {
        AttendanceSession session = sessionRepo.findById(sessionId).orElseThrow();

        // Sirf student attendance params lo (att_USN format)
        Map<String, String> studentAtt = new HashMap<>();
        params.forEach((k, v) -> {
            if (k.startsWith("att_")) {
                studentAtt.put(k.substring(4), v); // "att_1CS21001" → "1CS21001"
            }
        });
        attendanceService.saveAttendance(session, studentAtt);
        return "redirect:/teacher/attendance/" + assignId + "?saved=true";
    }

    // ─── MARKS - Enter marks ──────────────────────────────────────
    @GetMapping("/marks/{assignId}")
    public String marksPage(@PathVariable Long assignId,
                             @RequestParam(defaultValue = "Internal Test 1") String testName,
                             @AuthenticationPrincipal UserDetails ud, Model model) {
        Teacher teacher = getCurrentTeacher(ud);
        Assignment assignment = assignRepo.findById(assignId).orElseThrow();
        List<Student> students = studentRepo.findByCollegeClass(assignment.getCollegeClass());

        // Existing marks for this test
        Map<String, Integer> existingMarks = new HashMap<>();
        for (Marks m : marksService.getMarksByCourseAndTest(assignment.getCourse(), testName)) {
            existingMarks.put(m.getStudent().getUsn(), m.getMarksObtained());
        }

        model.addAttribute("teacher", teacher);
        model.addAttribute("assignment", assignment);
        model.addAttribute("students", students);
        model.addAttribute("testNames", MarksService.TEST_NAMES);
        model.addAttribute("selectedTest", testName);
        model.addAttribute("existingMarks", existingMarks);
        return "teacher/marks";
    }

    // ─── MARKS - Save marks ───────────────────────────────────────
    @PostMapping("/marks/{assignId}")
    public String saveMarks(@PathVariable Long assignId,
                             @RequestParam String testName,
                             @RequestParam Map<String, String> params,
                             @AuthenticationPrincipal UserDetails ud) {
        Assignment assignment = assignRepo.findById(assignId).orElseThrow();
        List<Student> students = studentRepo.findByCollegeClass(assignment.getCollegeClass());

        for (Student student : students) {
            String key = "marks_" + student.getUsn();
            if (params.containsKey(key)) {
                try {
                    int mark = Integer.parseInt(params.get(key));
                    marksService.saveMarks(student, assignment.getCourse(), testName, mark);
                } catch (NumberFormatException ignored) {}
            }
        }
        return "redirect:/teacher/marks/" + assignId + "?testName=" + testName + "&saved=true";
    }
}
