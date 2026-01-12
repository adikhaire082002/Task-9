package com.example.SpringTask9.CrudRepoExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public String addStudent(Student student) {
        try {
            studentRepo.save(student);
            return "Added Successfully";
        } catch (RuntimeException e) {
            return e.getLocalizedMessage();
        }
    }

    public Student getStudentById(int id) {
        Student student = studentRepo.findById(id).get();
        return student;
    }

    public List<Student> getAllStudents() {
        Iterable<Student> all = studentRepo.findAll();
        return (List<Student>) all;
    }

    public String deleteStudentById(int id) {
       try
       {
           Student student = studentRepo.findById(id).get();
           studentRepo.delete(student);
           return "Deleted Successfully";
       } catch (RuntimeException e) {
           return e.getLocalizedMessage();
       }
    }


}
