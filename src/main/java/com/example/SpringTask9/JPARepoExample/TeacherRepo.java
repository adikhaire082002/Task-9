package com.example.SpringTask9.JPARepoExample;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Integer> {
    List<Teacher> findByName(String name);
    Teacher findByNameAndAge(String name, int age);
    Teacher findByNameOrEmail(String name, String email);
    List<Teacher> findByAgeBetween(int min, int max);
    Slice<Teacher> findByOrderByNameAsc(Pageable pageable);
    List<Teacher> findByOrderByNameDesc();

    @Override
    Page<Teacher> findAll(Pageable pageable);

    @Query("SELECT t FROM Teacher t WHERE t.name LIKE %:name% ")
    List<Teacher> findByNameHave(@Param("name") String name);
}
