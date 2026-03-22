package org.hrd.springhomework002.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.InstructorRequest;
import org.hrd.springhomework002.model.response.ApiResponse;
import org.hrd.springhomework002.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
@Tag(name = "instructor-controller")
@RequiredArgsConstructor
public class InstructorController {
    private  final InstructorService instructorService;

    @GetMapping
    @Operation(summary = "Get all instructors")
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam Integer page, @RequestParam Integer size) {
        List<Instructor> instructors = instructorService.getAllInstructor(page, size);
            ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder()
                    .success(true)
                    .status(HttpStatus.OK.value())
                    .message("All Instructors fetched successfully")
                    .payload(instructors)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.ok(response);

    }
    @GetMapping("/{instructorId}")
    @Operation(summary = "Get instructor by ID")
    public ResponseEntity<ApiResponse<Instructor>> getAllInstructorById(@PathVariable Integer instructorId){
        if (instructorService.getAllInstructorById(instructorId) != null) {
            ApiResponse response = ApiResponse.builder()
                    .success(true)
                    .status(200)
                    .message("Instructor fetched successfully")
                    .payload(instructorService.getAllInstructorById(instructorId))
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        else {
            ApiResponse response = ApiResponse.builder()
                    .success(false)
                    .status(0)
                    .message("Instructor id " + instructorId + " not found")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PostMapping
    @Operation(summary = "Create a new instructor")
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody InstructorRequest instructorRequest){
        ApiResponse response = ApiResponse.builder()
                .success(true)
                .status(200)
                .message("Create Instructor successfully")
                .payload(instructorService.createInstructor(instructorRequest))
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @PutMapping("/{instructor-id}")
    @Operation(summary = "Update instructor by ID")
    public ResponseEntity<ApiResponse> updateInstructor(@PathVariable("instructor-id") Integer instructorId , @RequestBody InstructorRequest instructorRequest){

        if (instructorService.updateInstructor(instructorId , instructorRequest) != null) {
            ApiResponse response = ApiResponse.builder()
                    .success(true)
                    .status(200)
                    .message("Instructor update successfully")
                    .payload(instructorService.updateInstructor(instructorId , instructorRequest))
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.OK).body(response);


        }
        ApiResponse response = ApiResponse.builder()
                .success(false)
                .status(404)
                .message("No instructors found with the given ID")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);


        }

        @DeleteMapping("/{instructor-id}")
        @Operation(summary = "Delete instructor by ID")
    public Instructor deleteInstructor(@PathVariable("instructor-id") Integer instructorId){
        return instructorService.deleteInstructor(instructorId);

        }

    }






