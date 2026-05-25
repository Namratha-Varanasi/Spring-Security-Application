package com.example.spring_security_application.controller;

import com.example.spring_security_application.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> studentList = new ArrayList<>();

    public StudentController(){
        studentList.add(new Student(1,"John",80));
        studentList.add(new Student(2,"Jane",90));
        studentList.add(new Student(3,"Doe",85));
    }
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents(){

        return new ResponseEntity<>(studentList, HttpStatus.OK);
    }
    @PostMapping("/students")
    public ResponseEntity<String> addStudent(@RequestBody Student stud){
        studentList.add(stud);
        return new ResponseEntity<>("Student Added ", HttpStatus.OK);
    }
    @GetMapping("/csrf-token")
    public CsrfToken csrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

}
