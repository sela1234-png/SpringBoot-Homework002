package org.hrd.springhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.springhomework002.model.enitity.Course;
import org.hrd.springhomework002.model.request.CourseRequest;

import java.util.List;

@Mapper
public interface CourseRepository {
    @Results( id = "courseMapper" , value = {
            @Result(property = "courseId" , column = "course_id"),
            @Result(property = "courseName" , column = "course_name"),
            @Result(property = "description" , column = "description"),
            @Result(property = "instructor" , column ="instructor_id" ,
                    one = @One(select = "org.hrd.springhomework002.repository.InstructorRepository.findInstructorById")

            )
    })


    @Select("""
            SELECT * FROM courses 
            LIMIT #{size}
            OFFSET(#{page} - 1) * #{size}
        
        """)
    List<Course> findAllCourses(Integer page , Integer size);

    @ResultMap("courseMapper")
    @Select("""
            INSERT INTO courses (course_name, description, instructor_id)
            VALUES (#{course.courseName}, #{course.description}, #{course.instructorId})
            RETURNING *
            """)
    Course saveCourse(@Param("course") CourseRequest courseRequest);
    @ResultMap("courseMapper")
    @Select("""
            SELECT * FROM courses 
            WHERE course_id = #{courseId}
""")
    Course getCourseById(Integer courseId);
    @ResultMap("courseMapper")
    @Select("""
        UPDATE courses
        SET course_name = #{req.courseName},
            description = #{req.description} ,
            instructor_id = #{req.instructorId}
        WHERE course_id = #{id} 
        RETURNING *;

""")
    Course updateCourseById(@Param("id") Integer courseId,@Param("req") CourseRequest courseRequest);
    @ResultMap("courseMapper")
    @Select("""
            DELETE FROM courses WHERE course_id = #{id}
            RETURNING *;
            
"""
    )
    Course deleteCourseById(@Param("id") Integer courseId);
}
