package com.example.myJournalApp.repository;

import com.example.myJournalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

//MongoRepo have all crud operation, it use to do query on database
//for this we don't have to use @component i.e don't need to make a bean, its an special interface 'spring data mongodb' handle it when i autowired it anywhere it make it bean create an instance

//	•	MongoRepository → for simple CRUD
//	•	MongoTemplate →  for complex queries

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> { //it take 2 parameter-> collection entity(schema) and datatype of unique id

}
