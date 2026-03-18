package com.klu.service;

import com.klu.entity.Course;
import java.util.List;
import java.util.Optional;

public interface CourseService {

    List<Course> getAllCourses();

    Optional<Course> getCourseById(Long id);

    Course addCourse(Course course);

    Optional<Course> updateCourse(Long id, Course course);

    boolean deleteCourse(Long id);

    List<Course> searchByTitle(String title);
}