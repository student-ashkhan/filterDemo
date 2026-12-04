package com.example.filterDemo.controller;

import com.example.filterDemo.dto.Student;
import com.example.filterDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/student")
public class StudentController {
//    StudentService studentService;
//            StudentController(StudentService studentService){
//        this.studentService = studentService;
//            }

            @PostMapping
    public ResponseEntity<String> createStudent(){
//                studentService.createStudent();
                System.out.println("controller called");
                return ResponseEntity.ok("Student Created");
            }
}
