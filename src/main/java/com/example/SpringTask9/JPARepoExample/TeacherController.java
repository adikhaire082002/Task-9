package com.example.SpringTask9.JPARepoExample;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Teacher")
public class TeacherController {

    @Autowired
    TeacherService teacherService;

    @PostMapping("/addTeacher")
    public ResponseEntity<?> addTeacher(@RequestBody Teacher teacher) {
        String s = teacherService.addTeacher(teacher);
        return new ResponseEntity<>(s, HttpStatus.OK);
    }

    @PostMapping("/addTeachers")
    public ResponseEntity<?> addTeachers(@RequestBody List<Teacher> teachers) {
        try {
            String s = teacherService.saveAllTeachers(teachers);
            return new ResponseEntity<>(s, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getTeacher")
    public ResponseEntity<?> getTeacher(@RequestParam Integer id) {
        Teacher teacherById = teacherService.getTeacherById(id);
        return new ResponseEntity<>(teacherById, HttpStatus.OK);
    }

    @GetMapping("/getAllTeacher")
    public ResponseEntity<?> getAllTeacher(@RequestParam Integer page,
                                           @RequestParam Integer size,
                                           @RequestParam String sortBy,
                                           @RequestParam String order) {
        Page<Teacher> allTeachers = teacherService.getAllTeachers(page,size,sortBy,order);
        return new ResponseEntity<>(allTeachers, HttpStatus.OK);

    }

    @DeleteMapping("/deleteTeacher")
    public ResponseEntity<?> deleteTeacher(@RequestParam Integer id) {
        String s = teacherService.deleteTeacherById(id);
        return new ResponseEntity<>(s, HttpStatus.OK);
    }

    @GetMapping("/getByName")
    public ResponseEntity<?> getByName(@RequestParam String name) {
        try{
            List<Teacher> teacherByName = teacherService.getTeacherByName(name);
            return new ResponseEntity<>(teacherByName, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getByNameAndAge")
    public ResponseEntity<?> getByNameAndAge(@RequestParam String name,@RequestParam int age) {
        try{
            Teacher teacherByNameAndAge = teacherService.getTeacherByNameAndAge(name, age);
            return new ResponseEntity<>(teacherByNameAndAge, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getByNameOrEmail")
    public ResponseEntity<?> getByNameOrEmail(@RequestParam String name,@RequestParam String email) {
        try {
            Teacher teacherByNameOrEmail = teacherService.getByNameOrEmail(name, email);
            return new ResponseEntity<>(teacherByNameOrEmail, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getByAgeBetween")
    public ResponseEntity<?> getByAgeBetween(@RequestParam Integer min, @RequestParam Integer max) {
        try{
            List<Teacher> teacherByAgeBetween = teacherService.getTeacherByAgeBetween(min, max);
            return new ResponseEntity<>(teacherByAgeBetween, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getByAscName")
    public ResponseEntity<?> getByAscName(Pageable pageable) {
        try {
            Slice<Teacher> teacherByOrderByNameAsc = teacherService.getTeacherByOrderByNameAsc(pageable);
            return new ResponseEntity<>(teacherByOrderByNameAsc, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getByDscName")
    public ResponseEntity<?> getByDscName() {
        try{
            List<Teacher> teacherByOrderByNameDesc = teacherService.getTeacherByOrderByNameDesc();
            return new ResponseEntity<>(teacherByOrderByNameDesc, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/getTeacherNameContains")
    public ResponseEntity<?> getTeacherNameContains(@RequestParam String halfName) {
        try {
            List<Teacher> teacherByNameContains = teacherService.getTeacherNameContains(halfName);
            return new ResponseEntity<>(teacherByNameContains, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
