package com.example.studentportal.service;

import com.example.studentportal.entity.Student;
import com.example.studentportal.entity.Course;
import com.example.studentportal.repository.StudentRepository;
import com.example.studentportal.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    public Student register(Student student) {
        return studentRepository.save(student);
    }

    public Optional<Student> login(String email, String password) {
        Optional<Student> student = studentRepository.findByEmail(email);
        if (student.isPresent() && student.get().getPassword().equals(password)) {
            return student;
        }
        return Optional.empty();
    }

    public Optional<Student> getProfile(Long id) {
        return studentRepository.findById(id);
    }

    public Student updateProfile(Long id, Student updated) {
        Student student = studentRepository.findById(id).orElseThrow();
        student.setName(updated.getName());
        student.setEmail(updated.getEmail());
        // Only update password if provided
        if (updated.getPassword() != null && !updated.getPassword().isEmpty()) {
            student.setPassword(updated.getPassword());
        }
        return studentRepository.save(student);
    }

    public Student enrollCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();
        student.getCourses().add(course);
        return studentRepository.save(student);
    }

    public boolean unenrollCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Course course = courseRepository.findById(courseId).orElse(null);
        if (student == null || course == null) return false;
        boolean removed = student.getCourses().remove(course);
        if (removed) {
            studentRepository.save(student);
        }
        return removed;
    }
}
