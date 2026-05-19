package com.college.erp.service;

import com.college.erp.model.*;
import com.college.erp.repository.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MarksService {

    @Autowired
    private MarksRepository marksRepository;

    public static final List<String> TEST_NAMES = List.of(
        "Internal Test 1", "Internal Test 2", "Internal Test 3",
        "Event 1", "Event 2", "Semester End Exam"
    );

    // Student ke ek course ke saare marks
    public Map<String, Integer> getMarksForCourse(Student student, Course course) {
        List<Marks> marksList = marksRepository.findByStudentAndCourse(student, course);
        Map<String, Integer> result = new LinkedHashMap<>();
        for (String test : TEST_NAMES) result.put(test, 0);
        for (Marks m : marksList) result.put(m.getTestName(), m.getMarksObtained());
        return result;
    }

    // CIE = best 2 of 3 internal tests + event marks
    public int calculateCIE(Map<String, Integer> marks) {
        List<Integer> internals = new ArrayList<>();
        internals.add(marks.getOrDefault("Internal Test 1", 0));
        internals.add(marks.getOrDefault("Internal Test 2", 0));
        internals.add(marks.getOrDefault("Internal Test 3", 0));
        internals.sort(Collections.reverseOrder());
        int best2 = internals.get(0) + internals.get(1); // max 40
        int event1 = marks.getOrDefault("Event 1", 0);
        int event2 = marks.getOrDefault("Event 2", 0);
        return best2 + event1 + event2;
    }

    // Teacher marks save/update
    public void saveMarks(Student student, Course course, String testName, int marksObtained) {
        Optional<Marks> existing = marksRepository.findByStudentAndCourseAndTestName(student, course, testName);
        if (existing.isPresent()) {
            Marks m = existing.get();
            m.setMarksObtained(marksObtained);
            marksRepository.save(m);
        } else {
            marksRepository.save(new Marks(student, course, testName, marksObtained));
        }
    }

    // Course + test ke saare students ke marks (teacher view)
    public List<Marks> getMarksByCourseAndTest(Course course, String testName) {
        return marksRepository.findByCourseAndTestName(course, testName);
    }

    // Student ke saare courses ke marks
    public List<Marks> getAllMarksForStudent(Student student) {
        return marksRepository.findByStudent(student);
    }
}
