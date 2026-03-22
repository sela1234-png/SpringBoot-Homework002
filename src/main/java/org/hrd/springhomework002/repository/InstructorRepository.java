package org.hrd.springhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.springhomework002.model.enitity.Instructor;
import org.hrd.springhomework002.model.request.InstructorRequest;

import java.util.List;

@Mapper
public interface InstructorRepository {
    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name"),
            @Result(property = "instructorEmail", column = "instructor_email")
    })
    @Select("""
            SELECT  * FROM  instructors
            LIMIT #{size}
            OFFSET(#{page} - 1) * #{size}
            """)
    List<Instructor> findAllInstructors(Integer page, Integer size);

    @ResultMap("instructorMapper")
    @Select("""
            SELECT * FROM instructors
            WHERE instructor_id = #{instructorId}
            """)
    Instructor findInstructorById(Integer instructorId);

    @ResultMap("instructorMapper")
    @Select("""
    
    INSERT INTO  instructors(instructor_name , instructor_email)
    VALUES (#{instructorName} , #{instructorEmail})
    RETURNING * ;
            """)
    Instructor saveInstructor(InstructorRequest instructorRequest);
    @ResultMap("instructorMapper")
    @Select("""
    UPDATE instructors\s
    SET instructor_name = #{req.instructorName},
        instructor_email = #{req.instructorEmail}
    WHERE instructor_id = #{id}
        RETURNING *;
""")
    Instructor updateInstructor(@Param("id") Integer instructorId,@Param("req") InstructorRequest instructorRequest);
    @ResultMap("instructorMapper")
    @Select("""
            DELETE  FROM instructors WHERE instructor_id = #{id};
""")
    Instructor deleteInstructor( @Param("id") Integer instructorId);
}
