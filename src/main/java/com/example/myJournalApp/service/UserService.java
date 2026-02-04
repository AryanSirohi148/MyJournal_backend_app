package com.example.myJournalApp.service;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.repository.UserEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired   //spring automatically create an instance of it by making an bean and calling dependency injection
    private UserEntryRepository userEntryRepository;    //it have access to whole collection of JournalEntry(document) in mongodb, use for running query

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void saveNewUser(Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));   //enode the raw password
        users.setRoles(Arrays.asList("USER"));
        userEntryRepository.save(users);
    }

    public void saveAdmin(Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));   //enode the raw password
        users.setRoles(Arrays.asList("USER","ADMIN"));
        userEntryRepository.save(users);
    }

    public void saveUser(Users users){
        userEntryRepository.save(users);
    }

    public List<Users> findAll(){
        return userEntryRepository.findAll();
    }

    //find by id
    public Optional<Users> findById(ObjectId myId){
        return userEntryRepository.findById(myId);
    }

    //find by userName
    public Users findByUsername(String userName){
        return userEntryRepository.findByUserName(userName);
    }

    //delete by id
    public boolean deleteEntry(ObjectId myId){
        userEntryRepository.deleteById(myId);
        return true;
    }

    public boolean deleteEntry(String userName){
        userEntryRepository.deleteByUserName(userName);
        return true;
    }


}
