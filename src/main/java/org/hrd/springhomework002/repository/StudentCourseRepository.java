package org.hrd.springhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.springhomework002.model.enitity.Course;

import java.util.List;

@Mapper
public interface StudentCourseRepository {

    @Select("""
        SELECT c.* FROM courses c
        JOIN student_course sc ON c.course_id = sc.course_id
        WHERE sc.student_id = #{studentId}
    """)
    @Results({
            @Result(property = "courseId", column = "course_id", id = true),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "org.hrd.springhomework002.repository.InstructorRepository.findInstructorById"))
    })
    List<Course> getAllCoursesByStudentId(Integer studentId);
}