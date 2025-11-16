package com.example.course.registration.system.controller;

import com.example.course.registration.system.model.Course;
import com.example.course.registration.system.model.Courseregistry;
import com.example.course.registration.system.service.Courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins ="http://localhost:5500")
public class Coursecontroller {
    @Autowired
    Courseservice service;

    @GetMapping("/courses")
    public List<Course> getallcourse()
    {
        return service.getallcourse();
    }

    @GetMapping("/courses/enrolled")
    public List<Courseregistry> registeredcourse()
    {
        return service.registeredcourse();
    }
    @PostMapping("/courses/register")
    public String courseregister(@RequestParam("name") String name,
                                  @RequestParam("emailid") String emailid,
                                  @RequestParam("coursename") String coursename){
     service.courseregister(name,emailid,coursename);
    return " Congratulations! " +name+" enrollment successful for"+ coursename;
    }


}
