package org.hrd.springhomework002.service.impl;

import lombok.RequiredArgsConstructor;
import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.InstructorRequest;
import org.hrd.springhomework002.repository.InstructorRepository;
import org.hrd.springhomework002.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    @Override
    public List<Instructor> getAllInstructor(Integer page , Integer size) {
        return instructorRepository.findAllInstructors(page , size);
    }

    @Override
    public Instructor getAllInstructorById(Integer instructorId) {
        return instructorRepository.findInstructorById(instructorId);
    }

    @Override
    public Instructor createInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.saveInstructor(instructorRequest);
    }

    @Override
    public Instructor updateInstructor(Integer instructorId, InstructorRequest instructorRequest) {
        return instructorRepository.updateInstructor(instructorId , instructorRequest);
    }

    @Override
    public Instructor deleteInstructor(Integer instructorId) {
        return instructorRepository.deleteInstructor(instructorId);
    }


}
