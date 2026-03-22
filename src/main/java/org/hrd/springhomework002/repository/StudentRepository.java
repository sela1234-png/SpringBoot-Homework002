package org.hrd.springhomework002.repository;

import org.apache.ibatis.annotations.*;
import org.hrd.springhomework002.model.enitity.Student;
import org.hrd.springhomework002.model.enitity.Course;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "StudentMapper", value = {
            @Result(property = "studentId", column = "student_id", id = true),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "email", column = "email"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id",
                    many = @Many(select = "org.hrd.springhomework002.repository.StudentCourseRepository.getAllCoursesByStudentId")
            )
    })
    @Select("""
       SELECT * FROM students
       LIMIT #{size}
       OFFSET (#{page}-1) * #{size}
   """)
    List<Student> findAllStudents(@Param("page") Integer page, @Param("size") Integer size);
    @ResultMap("StudentMapper")
    @Select("SELECT * FROM students WHERE student_id = #{id}")
    Student getStudentById(@Param("id") Integer studentId);
    @Insert("""
    INSERT INTO students (student_name, email, phone_number)
    VALUES (#{studentName}, #{email}, #{phoneNumber})
""")
    @Options(useGeneratedKeys = true, keyProperty = "studentId", keyColumn = "student_id")
    void insertStudent(Student student);

    @Insert("""
        INSERT INTO student_course (student_id, course_id)
        VALUES (#{studentId}, #{courseId})
    """)
    void enrollStudent(@Param("studentId") Integer studentId, @Param("courseId") Integer courseId);

    @Update("""
    UPDATE students 
    SET student_name = #{studentName}, 
        email = #{email}, 
        phone_number = #{phoneNumber}
    WHERE student_id = #{studentId}
""")
    void updateStudent(Student student);


    @Delete("DELETE FROM student_course WHERE student_id = #{id}")
    void deleteStudentCourses(@Param("id") Integer studentId);

    @Delete("DELETE FROM students WHERE student_id = #{id}")
    void deleteStudentById(@Param("id") Integer studentId);
}