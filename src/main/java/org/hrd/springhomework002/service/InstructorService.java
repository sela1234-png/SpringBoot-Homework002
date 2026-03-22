package org.hrd.springhomework002.service;

import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.InstructorRequest;

import java.util.List;

public interface InstructorService {
    List<Instructor> getAllInstructor(Integer page, Integer size);


    Instructor getAllInstructorById(Integer instructorId);


    Instructor createInstructor(InstructorRequest instructorRequest);

    Instructor updateInstructor(Integer instructorId, InstructorRequest instructorRequest);

    Instructor deleteInstructor(Integer instructorId);
}
