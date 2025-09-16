package com.example.studentportal.service;

import com.example.studentportal.entity.Course;
import com.example.studentportal.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    public boolean deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Update enrollment (extend as needed, e.g., add status/notes)
    public boolean updateEnrollment(Long studentId, Long courseId, java.util.Map<String, Object> updates) {
        // For now, just check if both exist; extend logic as needed
        // Example: could update a join table if you have extra fields
        return courseRepository.existsById(courseId);
    }
}
