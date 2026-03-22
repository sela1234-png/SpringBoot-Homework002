package org.hrd.springhomework002.service;

import org.hrd.springhomework002.model.enitity.Student;
import org.hrd.springhomework002.model.request.StudentRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents(Integer page , Integer size);

    Student getStudentById(Integer studentId);
    Student createStudent(StudentRequest request);

    @Transactional
    Student updateStudent(Integer id, StudentRequest request);

    @Transactional
    void deleteStudent(Integer id);
}
