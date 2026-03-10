package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repository;

    @Override
    public Course addCourse(Course course) {
        return repository.save(course);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Course existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(course.getTitle());
            existing.setDuration(course.getDuration());
            existing.setFee(course.getFee());
            return repository.save(existing);
        }

        return null;
    }

    @Override
    public String deleteCourse(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Course Deleted Successfully";
        }
        return null;
    }

    @Override
    public Course getCourseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    @Override
    public List<Course> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}
