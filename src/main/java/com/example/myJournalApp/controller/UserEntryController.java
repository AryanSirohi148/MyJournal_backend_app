package com.example.myJournalApp.controller;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController  // for controling https request
@RequestMapping("/user")   //end-point
public class UserEntryController {

    @Autowired
    UserService userService;

    //get list of all users
    @GetMapping
    public List<Users> getAllUser(){
        return userService.findAll() ;
    }



    //update user detail and find user using its username, update only whne user is already login
    @PutMapping("")
    public ResponseEntity<?> updateUser(@RequestBody Users users){         //request body have new username and password that i want to set
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();     //securitycontextholder contain all the info of security of user of all login,username,password detail from header   //offcouse if user come to this line its mean he alraedy pass the http auth, mean he is login alsready
        String userName = authentication.getName();        //this is username
        Users usersInDB = userService.findByUsername(userName);
        usersInDB.setUserName(users.getUserName());
        usersInDB.setPassword(users.getPassword());
        userService.saveNewUser(usersInDB);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }


    @DeleteMapping
    public boolean deleteUser(){
       Authentication authentication = SecurityContextHolder.getContext().getAuthentication();     //this have the detail through which user login i.e. that send via cookie/header
       String userName = authentication.getName();
       userService.deleteEntry(userName);
       return true;
    }








}
