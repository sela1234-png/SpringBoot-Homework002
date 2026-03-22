CREATE DATABASE spring_boot_homework002;
CREATE TABLE instructors(
                            instructor_id SERIAL PRIMARY KEY ,
                            instructor_name VARCHAR(100) NOT NULL ,
                            instructor_email VARCHAR(100) NOT NULL
);
SELECT * FROM instructors ;
INSERT INTO instructors (instructor_name , instructor_email)
VALUES ('Ching Mony' , 'chingmony12@gmail.com'),
       ('Hong Meng' , 'hongmeng23@gmail.com');
SELECT * FROM instructors WHERE  instructor_id= 2;

UPDATE instructors
SET instructor_name = 'Hong Mengs'
WHERE instructor_id = 2
    RETURNING *;

DELETE FROM instructors WHERE instructor_id = 1 ;
CREATE TABLE courses (
                         course_id SERIAL PRIMARY KEY ,
                         course_name VARCHAR(100) NOT NULL ,
                         description VARCHAR(100) NOT NULL ,
                         instructor_id INT
                             REFERENCES instructors(instructor_id)
                                 ON DELETE CASCADE
                                 ON UPDATE CASCADE
                                 NOT NULL
);
SELECT * FROM courses ;

INSERT INTO courses(course_name , description , instructor_id)
VALUES ('UX / UI Design' , 'Focus on design website or mobile app look more beautiful' , 1),
       ('Java Programming' , 'Variable , Loop , Array , OOP , JDBC' , 2)

SELECT * FROM courses WHERE course_id = 5;
UPDATE courses
SET course_name = 'Spring Boot' ,
    description = 'Restful Api' ,
    instructor_id = '1'
WHERE course_id = 4
RETURNING *;
DELETE FROM courses WHERE course_id ;

CREATE TABLE students(
                         student_id SERIAL PRIMARY KEY ,
                         student_name VARCHAR(100) NOT NULL,
                         email VARCHAR(100) NOT NULL ,
                         phone_number VARCHAR(100)
);
CREATE TABLE student_course (
                                student_id INT REFERENCES students(student_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
                                course_id INT REFERENCES courses(course_id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
                                PRIMARY KEY (student_id, course_id)
);
SELECT * FROM students ;
INSERT INTO students (student_name, email, phone_number)
VALUES ('sela', 'example@gmail.com', 'string')
    RETURNING student_id;

INSERT INTO student_course (student_id, course_id)
VALUES (2, 4);
SELECT c.* FROM courses c
                    JOIN student_course sc ON c.course_id = sc.course_id
WHERE sc.student_id = 2;

SELECT * FROM students WHERE student_id = 2;

UPDATE students
SET student_name = 'my',
    email = 'string',
    phone_number = 'string'
WHERE student_id = 2;
ALTER TABLE student_course
DROP CONSTRAINT IF EXISTS student_course_student_id_fkey;
ALTER TABLE student_course
ADD CONSTRAINT student_course_student_id_fkey
FOREIGN KEY (student_id) REFERENCES students(student_id)
ON DELETE CASCADE;