package com.example.course.registration.system.repository;

import com.example.course.registration.system.model.Course;
import com.example.course.registration.system.model.Courseregistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Courserepository extends JpaRepository<Course,Integer>{
}
