package com.klu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.model.Student;
import com.klu.service.StudentService;
import com.klu.exception.InvalidInputException;
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } 
        catch(NumberFormatException e) {
            throw new InvalidInputException("Invalid student ID format. ID must be a number.");
        }

        return studentService.getStudentById(studentId);
    }
}