package org.hrd.springhomework002.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.IntegerRange;
import org.hrd.springhomework002.model.enitity.Course;
import org.hrd.springhomework002.model.request.CourseRequest;
import org.hrd.springhomework002.model.response.ApiResponse;
import org.hrd.springhomework002.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    @Operation(summary = "Get all courses")
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam Integer page, @RequestParam Integer size) {

        List<Course> courses = courseService.getAllCourses(page, size);
        if (courses != null && !courses.isEmpty()) {
            ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder()
                    .success(true)
                    .status(200)
                    .message("All courses fetched successfully")
                    .payload(courses)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder()
                    .success(false)
                    .status(404)
                    .message("No course found")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }


    @PostMapping
    @Operation(summary = "Create a new course")

    public ResponseEntity<ApiResponse<Course>> createNewCourse(@RequestBody CourseRequest courseRequest) {
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true)
                .status(201)
                .message("New courses created successfully")
                .payload(courseService.createCourse(courseRequest))
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("/{course-id}")
    @Operation(summary = "Get course by ID")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Integer courseId) {
        if (courseService.getCourseById(courseId) != null) {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(true)
                    .status(200)
                    .message("Get courses by id " + courseId + " created successfully")
                    .payload(courseService.getCourseById(courseId))
                    .build();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(false)
                .status(404)
                .message("Not found course id :  " + courseId)
                .payload(courseService.getCourseById(courseId))
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PutMapping("/{course-id}")
    @Operation(summary = "Update course by ID")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(
            @PathVariable("course-id") Integer courseId,
            @RequestBody CourseRequest courseRequest) {

        Course updatedCourse = courseService.updateCourseById(courseId, courseRequest);

        if (updatedCourse != null) {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(true)
                    .status(200)
                    .message("Update course id " + courseId + " successfully")
                    .payload(updatedCourse)
                    .build();
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false)
                    .status(404)
                    .message("Not found course id: " + courseId)
                    .payload(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    @DeleteMapping("/{course-id}")
    @Operation(summary = "Delete course by ID")
    public ResponseEntity<ApiResponse<Void>> deleteCourseById(@PathVariable("course-id") Integer courseId) {

        Course isDeleted = courseService.deleteCourseById(courseId);

        if (isDeleted != null) {
            return ResponseEntity.ok(ApiResponse.<Void>builder()
                    .success(true)
                    .status(200)
                    .message("Deleted course id " + courseId + " successfully")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Void>builder()
                    .success(false)
                    .status(404)
                    .message("Cannot delete. Course id " + courseId + " not found")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build());
        }
    }
}



