//package com.example.myJournalApp.controller;
//
//import com.example.myJournalApp.schema.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import javax.print.attribute.standard.JobHoldUntil;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//
//@RestController  // for controling https request
//@RequestMapping("/_journal")   //end-point
//public class JournalEntryController {
//    private HashMap<Long,JournalEntry> journalEntries = new HashMap<>();
//
//    @GetMapping
//    public ArrayList<JournalEntry> getAll(){
//        return new ArrayList<>(journalEntries.values());
//    }
//
//    @PostMapping
//    boolean createEntry(@RequestBody JournalEntry myentry){  //@Request body: hey spring please take the data from request body and turn it into an java object that i can use in my code
//        journalEntries.put(myentry.getId(),myentry);
//        return true;
//    }
//
//    @GetMapping("/id/{myId}")
//    public JournalEntry getById(@PathVariable Long myId){
//        return journalEntries.get(myId);
//    }
//
//    @DeleteMapping("/id/{myId}")
//    public JournalEntry deleteById(@PathVariable Long myId){
//        if(journalEntries.containsKey(myId)){
//            return journalEntries.remove(myId);
//        }else{
//            return null;   //id don't exist
//        }
//    }
//
//    @PutMapping("id/{myId}")
//    public boolean updateById(@PathVariable Long myId, @RequestBody JournalEntry myEntry){
//        journalEntries.put(myId,myEntry);
//        return true;
//    }
//}
