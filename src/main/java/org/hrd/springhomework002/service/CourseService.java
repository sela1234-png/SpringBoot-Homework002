package org.hrd.springhomework002.service;

import org.hrd.springhomework002.model.enitity.Course;
import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.CourseRequest;

import java.util.List;
import java.util.UUID;

public interface CourseService {
    List<Course> getAllCourses(Integer page , Integer size);
    Course createCourse(CourseRequest courseRequest);

    Course getCourseById(Integer courseId);

    Course updateCourseById(Integer courseId, CourseRequest courseRequest);
    Course deleteCourseById(Integer courseId);
}
