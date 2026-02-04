package com.example.myJournalApp.controller;

import com.example.myJournalApp.entity.JournalEntry;
import com.example.myJournalApp.entity.Users;
import com.example.myJournalApp.service.JournalEntryService;
import com.example.myJournalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController  // for controling https request
@RequestMapping("/journal")   //end-point
public class JournalEntryController {

    @Autowired
    JournalEntryService journalEntryService;
    @Autowired
    UserService userService;



    //create an entry in DB that map to an Particular user
    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        journalEntryService.saveEntry(myEntry,userName);
        return new ResponseEntity<>(myEntry,HttpStatus.CREATED);
    }


    //get all List of Journal Entry of an Particular user, the cond is the user already login then only he/she can see his/her journal -> login mean everytime when he send an http request it all send login detail in cookies/header, from here we can find his/her login credential
    @GetMapping
    public List<JournalEntry> getAll(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        Users users = userService.findByUsername(userName);
        return users.getJournalEntries();
    }


    //find the journal by id and return with http status also using ResponseEntity CLASS
    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        Users user = userService.findByUsername(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry = journalEntryService.findById(myId);    //the box may contain the entity or not
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        else return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }



    @DeleteMapping("/{journalId}")
    public ResponseEntity<?> deleteEntry(@PathVariable ObjectId journalId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
       return journalEntryService.deleteEntry(journalId,userName);
    }

    //give new data in Request Body, update the data using id
    @PutMapping("/{myId}")
    public ResponseEntity<JournalEntry> updateJournalById( @PathVariable ObjectId myId, @RequestBody JournalEntry newEntry
    ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        Users user = userService.findByUsername(userName);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()) {     //only if  i find the id in user list then only i update bec it granty me ki the myId is of journal entry of same user
            JournalEntry oldEntry = journalEntryService.findById(myId).orElse(null);
            oldEntry.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : oldEntry.getTitle());
            oldEntry.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : oldEntry.getContent());

            journalEntryService.saveEntry(oldEntry);   // we have make change in java obj now we have to save/update in collection to
            return new ResponseEntity<>(oldEntry, HttpStatus.OK);
        }else{  //the id is not of user
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }


    }







}
