package org.hrd.springhomework002.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.hrd.springhomework002.model.enitity.Student;
import org.hrd.springhomework002.model.request.StudentRequest;
import org.hrd.springhomework002.model.response.ApiResponse;
import org.hrd.springhomework002.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@Tag(name = "student-controller")
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    @Operation(summary = "Get all students")
    public ResponseEntity<List<Student>> getAllStudents(@RequestParam Integer page , @RequestParam Integer size){
    List<Student> students = studentService.getAllStudents(page , size);
        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder()
                .success(true)
                .status(200)
                .message("All students fetched successfully")
                .payload(students)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response.getPayload());
    }
    @GetMapping("/{student-id}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<Student> getStudentById(@PathVariable("student-id")  Integer studentId){
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .status(200)
                .message("All students fetched successfully")
                .payload(studentService.getStudentById(studentId))
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response.getPayload());
    }

    @PostMapping
    @Operation(summary = "Create a new student")
    public ResponseEntity<Student> createStudent(@RequestBody StudentRequest request) {

        if ( studentService.createStudent(request) != null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(true)
                    .status(201)
                    .message("Create students  successfully")
                    .payload(studentService.createStudent(request))
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getPayload());
        }
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(false)
                .status(404)
                .message("Internal server Error")
                .payload(studentService.createStudent(request))
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response.getPayload());

    }

    @PutMapping("/{student-id}")
    @Operation(summary = "Update student by ID")
    public ResponseEntity<ApiResponse<Student>> updateStudent(
            @PathVariable("student-id") Integer studentId,
            @RequestBody StudentRequest studentRequest) {

        Student updatedStudent = studentService.updateStudent(studentId, studentRequest);

        if (updatedStudent == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Student>builder()
                            .success(false)
                            .status(404)
                            .message("Student with ID " + studentId + " not found")
                            .timestamp(LocalDateTime.now())
                            .build());
        }

        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .status(200)
                .message("Student and courses updated successfully")
                .payload(updatedStudent)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable("student-id") Integer studentId) {

        Student existingStudent = studentService.getStudentById(studentId);

        if (existingStudent == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .status(404)
                            .message("Student with ID " + studentId + " not found")
                            .timestamp(LocalDateTime.now())
                            .build());
        }

        studentService.deleteStudent(studentId);

        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .status(200)
                .message("Student deleted successfully")
                .timestamp(LocalDateTime.now())
                .build());
    }
}
