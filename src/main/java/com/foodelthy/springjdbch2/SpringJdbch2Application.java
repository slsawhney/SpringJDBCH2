package com.foodelthy.springjdbch2;

import com.foodelthy.springjdbch2.student.model.Student;
import com.foodelthy.springjdbch2.student.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbch2Application {

    public static void main(String[] args) {

        ApplicationContext applicationContext = SpringApplication.run(SpringJdbch2Application.class, args);

        Student student = applicationContext.getBean(Student.class);
        student.setId(4);
        student.setName("John");
        student.setRollNumber("CSE1236");

        StudentService studentService = applicationContext.getBean(StudentService.class);

        studentService.saveStudent(student);

        List<Student> students = studentService.getStudents();
        System.out.println(students);
    }

}
