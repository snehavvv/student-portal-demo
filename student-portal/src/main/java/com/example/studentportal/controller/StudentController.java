
package com.example.studentportal.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.studentportal.entity.Student;
import com.example.studentportal.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student studentDto) {
        // Implement registration logic
        Student saved = studentService.register(studentDto);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Map<String, String> loginDto) {
        String email = loginDto.get("email");
        String password = loginDto.get("password");
        if (email == null || password == null) {
            return ResponseEntity.badRequest().body("Email and password are required");
        }
    return studentService.login(email, password)
        .<ResponseEntity<Object>>map(student -> ResponseEntity.ok(Map.of("id", student.getId(), "name", student.getName(), "email", student.getEmail())))
        .orElse(ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentProfile(@PathVariable Long id) {
        return studentService.getProfile(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable Long id, @RequestBody Student updateDto) {
        Student updated = studentService.updateProfile(id, updateDto);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/enroll/{courseId}")
    public ResponseEntity<?> enrollCourse(@PathVariable Long id, @PathVariable Long courseId) {
        Student student = studentService.enrollCourse(id, courseId);
        return ResponseEntity.ok(student);
    }

    @PostMapping("/{id}/unenroll/{courseId}")
    public ResponseEntity<?> unenrollCourse(@PathVariable Long id, @PathVariable Long courseId) {
        boolean result = studentService.unenrollCourse(id, courseId);
        if (result) {
            return ResponseEntity.ok(Map.of("message", "Unenrolled successfully"));
        } else {
            return ResponseEntity.status(400).body(Map.of("error", "Not enrolled in this course or invalid IDs"));
        }
    }
}
