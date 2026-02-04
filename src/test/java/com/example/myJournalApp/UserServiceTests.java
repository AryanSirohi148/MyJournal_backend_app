package com.example.myJournalApp;

import com.example.myJournalApp.repository.UserEntryRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest    //👉 @SpringBootTest starts the full Spring Boot application for testing, so all beans are created and can be autowired
public class UserServiceTests {

    @Autowired
    private UserEntryRepository userEntryRepository;

    @BeforeEach              //@BeforeAll Runs only once before any tests run. @BeforeEach Runs before every test method, similarly there are @AfterEach and @AfterAll
    @ParameterizedTest
    @ValueSource(strings = {       //if there are one parameter in each fun call then use @valueSource otherwise for multiple parameter use @CsvSource
            "rohit",
            "shyam",
            "aryan"
    })
    public void testFindByUsername(String name){
        assertNotNull(userEntryRepository.findByUserName(name),"failed for: "+name);   //assert meaning "dava karna" ki hum dava karrhe ha ki is null nhi hoga
    }



//    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "5,5,10",
            "1,2,5"
    })
    public void test(int a, int b,int result){
        assertEquals(result,a+b);
    }
}
