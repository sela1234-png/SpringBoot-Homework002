package org.hrd.springhomework002.service.impl;

import lombok.RequiredArgsConstructor;
import org.hrd.springhomework002.model.enitity.Student;
import org.hrd.springhomework002.model.request.StudentRequest;
import org.hrd.springhomework002.repository.StudentRepository;
import org.hrd.springhomework002.service.StudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
   private final StudentRepository studentRepository;
    @Transactional
    @Override

    public List<Student> getAllStudents(Integer page, Integer size) {
        return studentRepository.findAllStudents(page , size);
    }

    @Override
    public Student getStudentById(Integer studentId) {
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Student createStudent(StudentRequest request) {
        Student student = new Student();
        student.setStudentName(request.getStudentName());
        student.setEmail(request.getEmail());
        student.setPhoneNumber(request.getPhoneNumber());
        studentRepository.insertStudent(student);

        if (request.getCourseId() != null && !request.getCourseId().isEmpty()) {
            for (Integer cid : request.getCourseId()) {
                studentRepository.enrollStudent(student.getStudentId(), cid);
            }
        }
        return studentRepository.getStudentById(student.getStudentId());
    }


    @Override
    public Student updateStudent(Integer id, StudentRequest request) {
        Student existingStudent = studentRepository.getStudentById(id);
        if (existingStudent == null) {
            return null;
        }

        existingStudent.setStudentName(request.getStudentName());
        existingStudent.setEmail(request.getEmail());
        existingStudent.setPhoneNumber(request.getPhoneNumber());
        studentRepository.updateStudent(existingStudent);

        studentRepository.deleteStudentCourses(id);

        if (request.getCourseId() != null && !request.getCourseId().isEmpty()) {
            for (Integer cid : request.getCourseId()) {
                studentRepository.enrollStudent(id, cid);
            }
        }

        return studentRepository.getStudentById(id);
    }

    @Override
    public void deleteStudent(Integer id) {
        studentRepository.deleteStudentCourses(id);
        studentRepository.deleteStudentById(id);
    }
}
