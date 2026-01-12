package com.example.SpringTask9.JPARepoExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    TeacherRepo teacherRepo;

    public String addTeacher(Teacher teacher) {
        try {
            teacherRepo.save(teacher);
            return "Added Successfully";
        } catch (RuntimeException e) {
            return e.getLocalizedMessage();
        }
    }

    public Teacher getTeacherById(int id) {
        Teacher teacher = teacherRepo.findById(id).get();
        return teacher;
    }

    public Page<Teacher> getAllTeachers(int page, int size,String sortBy, String order) {
        Sort sort = order.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Teacher> all = teacherRepo.findAll(pageable);
        return all;
    }

    public String deleteTeacherById(int id) {
        try
        {
            Teacher teacher = teacherRepo.findById(id).get();
            teacherRepo.delete(teacher);
            return "Deleted Successfully";
        } catch (RuntimeException e) {
            return e.getLocalizedMessage();
        }
    }

    public String saveAllTeachers(List<Teacher> teachers) {
        try {
            teacherRepo.saveAll(teachers);
            teacherRepo.flush();
            return "Saved Successfully";
        } catch (RuntimeException e) {
            return e.getLocalizedMessage();
        }
    }

    public List<Teacher> getTeacherByName(String name) {
        List<Teacher> byName = teacherRepo.findByName(name);
        return byName;
    }

    public List<Teacher> getTeacherByAgeBetween(int min, int max) {
        List<Teacher> teachers = teacherRepo.findByAgeBetween(min, max);
        return teachers;
    }

    public Slice<Teacher> getTeacherByOrderByNameAsc(Pageable pageable) {
        Slice<Teacher> teachers = teacherRepo.findByOrderByNameAsc(pageable);
        return teachers;

    }

    public List<Teacher> getTeacherByOrderByNameDesc() {
        List<Teacher> teachers = teacherRepo.findByOrderByNameDesc();
        return teachers;
    }

    public Teacher getTeacherByNameAndAge(String name, int age) {
        Teacher byNameAndAge = teacherRepo.findByNameAndAge(name, age);
        return byNameAndAge;
    }

    public Teacher getByNameOrEmail(String name, String email) {
        Teacher byNameOrEmail = teacherRepo.findByNameOrEmail(name, email);
        return byNameOrEmail;
    }

    public List<Teacher> getTeacherNameContains(String name) {
        List<Teacher> byName = teacherRepo.findByNameHave(name);
        return byName;
    }
}
