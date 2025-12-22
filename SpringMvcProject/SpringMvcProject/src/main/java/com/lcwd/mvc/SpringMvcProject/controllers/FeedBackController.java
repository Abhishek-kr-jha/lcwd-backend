package com.lcwd.mvc.SpringMvcProject.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class FeedBackController {
    //@ RequestMapping(value= "/feedbacks", method = RequestMethod.GET)

    @GetMapping("/feedbacks")
    public List<String>getFeedback(){
        List<String>feedbacks = Arrays.asList("Good",
                "Nice course",
                "valuable thing");
        return  feedbacks;
    }
    //@ RequestMapping(value= "/create-feedback", method = RequestMethod.POST)

    @PostMapping("/create-Feedback")
    public String createFeedbacks(){
        System.out.println("feed back created");
        return  "created feedbacks";
    }
    /*
    @PUTMapping
    @DeleteMapping
    @PatchMapping
     */
}
