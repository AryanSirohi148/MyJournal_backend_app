package com.example.myJournalApp.controller;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.service.UserDetailsServiceImpl;
import com.example.myJournalApp.service.UserService;
import com.example.myJournalApp.utilis.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController   //use on class, it mean this class can control http resquests
@RequestMapping("/public")
@Slf4j
public class publicController {

    @Autowired
    UserService userService;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserDetailsServiceImpl userDetailsService;

    @Autowired
    JwtUtil jwtUtil;

    @GetMapping("/health-check")
    public static String healthCheck(){
        return "everything is working!";
    }

    //add user in DB, anyone can do this without auth
    @PostMapping("/signup")
    public void createUser(@RequestBody Users users){
        userService.saveNewUser(users);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody Users user){
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));   //internally this call UserDetailServiceIMp  get the user detail and also enocode the password and check authetication
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUserName());
            String jwt = jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            log.error("Exception occured while createAuthenticationToken" + e);
            return  new ResponseEntity<>("Incorrect username or password",HttpStatus.BAD_REQUEST);
        }
    }
}
