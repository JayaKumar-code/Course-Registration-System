package com.example.course.registration.system.service;

import com.example.course.registration.system.model.Course;
import com.example.course.registration.system.model.Courseregistry;
import com.example.course.registration.system.repository.Courseenrolled;
import com.example.course.registration.system.repository.Courserepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Courseservice {
    @Autowired
    Courserepository repository;
    
    @Autowired
    Courseenrolled courserepository;

    public List<Course> getallcourse() {
        return repository.findAll();
    }

    public List<Courseregistry> registeredcourse() {
        return courserepository.findAll();
    }

    public String courseregister(String name, String emailid, String coursename) {
        Courseregistry courseregistry = new Courseregistry(name,emailid,coursename);
       courserepository.save(courseregistry);
       return "successful";
    }
}
