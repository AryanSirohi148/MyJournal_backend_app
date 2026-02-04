package com.example.myJournalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TestingController {

    @GetMapping
    public static String hello(){
        return "hello! how are you?";
    }

    @GetMapping("/bye")
    public static String bye(){
        return "Bye! see you again";
    }
}
