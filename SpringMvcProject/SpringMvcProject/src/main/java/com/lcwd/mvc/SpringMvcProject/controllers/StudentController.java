package com.lcwd.mvc.SpringMvcProject.controllers;


import com.lcwd.mvc.SpringMvcProject.models.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    //create student
    /*
     data : required
     we are receiving in json format
     json --> java object ==> deserialization with the help of @Requestbody
     java object => serialization


     */
    @PostMapping("/create")
    public ResponseEntity<List<Student>>createStudent(@RequestBody List<Student> students){
        System.out.println(students);
        System.out.println("Student list size : " +students.size());
//        we have to create student
//        System.out.println(data);
//        Object name = data.get("name");
//        Object emp = data.get("empId");
//        System.out.println("Name: " +name);
//        System.out.println("empId: " +emp);
//        List<String>foods = Arrays.asList("Pizza","Burger");
//        System.out.println(foods);

//        Map<String, Object>data = new HashMap<>();
//        data.put("content",students);
//        data.put("error","No error found");
//        data.put("currentData",new Date());
//        data.put("SystemInformation",System.getProperties());
        return new ResponseEntity<>(students, HttpStatus.CREATED);



    }

}
