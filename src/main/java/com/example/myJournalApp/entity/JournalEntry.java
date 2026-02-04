package com.example.myJournalApp.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "journal_Entries")  //we this annotation spring map this class to mongodb collection like we study in ORM, this annotation say to spring that this class is map to an mongodb collection, every instance of JournalEntry(class) correspond to an documnent in an collection of mongodb; in simple word this class is map to an collection
@Data    //Lombok     -> Equivalent to @Getter @Setter @RequiredArgsConstructor @ToString @EqualsAndHashCode.
public class JournalEntry {   //this is my schema of journal
    @Id
    private ObjectId id;

    private String title;

    private String content;

    private LocalDateTime date;



}
