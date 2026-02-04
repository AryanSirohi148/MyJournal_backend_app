package com.example.myJournalApp.controller;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.HTML;
import java.awt.desktop.UserSessionEvent;
import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    UserService userService;

    //get list of all users
    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers(){
        List<Users> all_users = userService.findAll();
        if(all_users!=null && !all_users.isEmpty()){
            return new ResponseEntity<>(all_users, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    //add Admin,   only admin can add another admin
    @PostMapping("/create-admin-user")
    public void createAdmin(@RequestBody Users user){
        userService.saveAdmin(user);
    }
}
