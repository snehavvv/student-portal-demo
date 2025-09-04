package com.example.studentportal.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {
    // Autowire service here

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Object courseDto) {
        // Implement add course logic (Admin only)
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<?> listCourses() {
        // Implement list courses logic
        return ResponseEntity.ok().build();
    }
}
