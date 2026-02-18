package com.devank.student;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentRepo studentRepo;

    // 🔹 GET all students
    @GetMapping("/getStudents")
    public List<Student> getStudents() {
        return studentRepo.findAll();
    }

   
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentRepo.save(student);
    }
}
