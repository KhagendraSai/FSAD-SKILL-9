package com.klu.service;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.klu.model.Student;
import com.klu.exception.StudentNotFoundException;

@Service
public class StudentService {
    private static Map<Integer, Student> studentDB = new HashMap<>();

    static {
        studentDB.put(1, new Student(1, "Rahul", "CSE"));
        studentDB.put(2, new Student(2, "Anita", "ECE"));
    }
    public Student getStudentById(int id) {

        Student student = studentDB.get(id);

        if(student == null) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        return student;
    }
}