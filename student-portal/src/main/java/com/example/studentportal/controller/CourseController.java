
package com.example.studentportal.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private com.example.studentportal.service.CourseService courseService;

    // CREATE course
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody com.example.studentportal.entity.Course course) {
        return ResponseEntity.ok(courseService.addCourse(course));
    }

    // READ all courses
    @GetMapping
    public ResponseEntity<?> listCourses() {
        return ResponseEntity.ok(courseService.listCourses());
    }

    // DELETE course by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        boolean deleted = courseService.deleteCourse(id);
        if (deleted) {
            return ResponseEntity.ok().body("Course deleted");
        } else {
            return ResponseEntity.status(404).body("Course not found");
        }
    }

    // UPDATE enrolled course (for student)
    @PutMapping("/enrollment/{studentId}/{courseId}")
    public ResponseEntity<?> updateEnrollment(@PathVariable Long studentId, @PathVariable Long courseId, @RequestBody Map<String, Object> updates) {
        // Example: update enrollment status or notes (extend as needed)
        boolean updated = courseService.updateEnrollment(studentId, courseId, updates);
        if (updated) {
            return ResponseEntity.ok().body("Enrollment updated");
        } else {
            return ResponseEntity.status(400).body("Failed to update enrollment");
        }
    }
}
