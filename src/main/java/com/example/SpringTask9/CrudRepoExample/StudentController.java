package com.example.SpringTask9.CrudRepoExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/addStudent")
    public ResponseEntity<?> addStudent(Student student) {
        String s = studentService.addStudent(student);
        return new ResponseEntity<>(s, HttpStatus.OK);
    }

    @GetMapping("/getStudent")
    public ResponseEntity<?> getStudent(Integer id) {
        Student studentById = studentService.getStudentById(id);
        return new ResponseEntity<>(studentById, HttpStatus.OK);
    }

    @GetMapping("/getAllStudent")
    public ResponseEntity<?> getAllStudent() {
        List<Student> allStudents = studentService.getAllStudents();
        return new ResponseEntity<>(allStudents, HttpStatus.OK);

    }

    @DeleteMapping("/deleteStudent")
    public ResponseEntity<?> deleteStudent(Integer id) {
        String s = studentService.deleteStudentById(id);
        return new ResponseEntity<>(s, HttpStatus.OK);

    }
}
