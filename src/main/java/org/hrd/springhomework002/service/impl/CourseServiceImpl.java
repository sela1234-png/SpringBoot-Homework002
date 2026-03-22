package org.hrd.springhomework002.service.impl;

import lombok.RequiredArgsConstructor;
import org.hrd.springhomework002.model.enitity.Course;
import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.CourseRequest;
import org.hrd.springhomework002.repository.CourseRepository;
import org.hrd.springhomework002.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl  implements CourseService {
    private final CourseRepository courseRepository;


    @Override
    public List<Course> getAllCourses(Integer page, Integer size) {
        return courseRepository.findAllCourses(page , size);
    }

    @Override
    public Course createCourse(CourseRequest courseRequest) {
        return courseRepository.saveCourse(courseRequest);
    }

    @Override
    public Course getCourseById(Integer courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Course updateCourseById(Integer courseId, CourseRequest courseRequest) {
        return courseRepository.updateCourseById(courseId , courseRequest);
    }

    @Override
    public Course deleteCourseById(Integer courseId) {
        return courseRepository.deleteCourseById(courseId);
    }
}
