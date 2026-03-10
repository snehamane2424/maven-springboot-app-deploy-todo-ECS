package com.school.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.school.model.Student;
import com.school.repository.StudentRepository;

@Service
public class StudentService {

@Autowired
StudentRepository repo;

public Student saveStudent(Student s) {

return repo.save(s);

}

public List<Student> getStudents() {

return repo.findAll();

}

}