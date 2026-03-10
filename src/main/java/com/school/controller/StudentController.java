package com.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.school.model.Student;
import com.school.service.StudentService;

@RestController
@RequestMapping("/students")

public class StudentController {

@Autowired
StudentService service;

@PostMapping
public Student addStudent(@RequestBody Student s){

return service.saveStudent(s);

}

@GetMapping
public List<Student> getStudents(){

return service.getStudents();

}

}