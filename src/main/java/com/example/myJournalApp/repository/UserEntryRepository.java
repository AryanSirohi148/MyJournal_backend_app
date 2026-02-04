package com.example.myJournalApp.repository;

import com.example.myJournalApp.entity.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

//MongoRepo have all crud operation, it use to do query on database
//for this we don't have to use @component i.e don't need to make a bean, its an special interface 'spring data mongodb' handle it when i autowired it anywhere it make it bean create an instance
@Repository
public interface UserEntryRepository extends MongoRepository<Users, ObjectId> {  //it take 2 parameter-> collection entity(schema) and datatype of unique id

     Users findByUserName(String userName);    //Spring Data generates the query automatically by reading the method name.

    void deleteByUserName(String userName);
}
