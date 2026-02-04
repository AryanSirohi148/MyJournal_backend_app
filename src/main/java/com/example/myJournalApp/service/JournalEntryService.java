package com.example.myJournalApp.service;

import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.repository.JournalEntryRepository;
import com.example.myJournalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

@Component
public class JournalEntryService {

    @Autowired   //spring automatically create an instance of it by making an bean and calling dependency injection
    private JournalEntryRepository journalEntryRepository;    //it have access to whole collection of JournalEntry(document) in mongodb, use for running query
    @Autowired
    private UserService userService;

    //add entry in both journal entries collection and user list
//    @Transactional                                                            //this create transaction context container for maintain atomicity and isolation for this function
    public void saveEntry(JournalEntry myEntry, String userName){
        Users users = userService.findByUsername(userName);                    //get the user
        myEntry.setDate(LocalDateTime.now());
        JournalEntry savedEntry = journalEntryRepository.save(myEntry);        ///it return the saved entry reference
        users.getJournalEntries().add(savedEntry);                             //add journal entry in user list
        ///what if due to some error code break here to handle this we use @Transaction
        ///user.setUserName(null);       //username can be null, it throw exception
        userService.saveUser(users);   //saved user back
    }

    //fun overloading
    public void saveEntry(JournalEntry myEntry){
        journalEntryRepository.save(myEntry);
    }

    public List<JournalEntry> find(){
        return journalEntryRepository.findAll();
    }

    //find by id
    public Optional<JournalEntry> findById(ObjectId myId){
        return journalEntryRepository.findById(myId);
    }

    //delete by id
    public ResponseEntity<?> deleteEntry(ObjectId myId, String userName){
        Users users = userService.findByUsername(userName);
        boolean removed = users.getJournalEntries().removeIf(x -> x!=null && x.getId().equals(myId));
        if(removed){
            journalEntryRepository.deleteById(myId);
            userService.saveUser(users);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
}
