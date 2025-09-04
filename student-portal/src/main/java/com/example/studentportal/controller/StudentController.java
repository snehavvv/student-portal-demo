package com.example.studentportal.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    // Autowire service here

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Object studentDto) {
        // Implement registration logic
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Object loginDto) {
        // Implement login validation logic
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentProfile(@PathVariable Long id) {
        // Implement get profile logic
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Long id, @RequestBody Object updateDto) {
        // Implement update profile logic
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/enroll/{courseId}")
    public ResponseEntity<?> enrollCourse(@PathVariable Long id, @PathVariable Long courseId) {
        // Implement enroll logic
        return ResponseEntity.ok().build();
    }
}
