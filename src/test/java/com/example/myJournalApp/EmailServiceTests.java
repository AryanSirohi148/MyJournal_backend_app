package com.example.myJournalApp;

import com.example.myJournalApp.service.EmailService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @ParameterizedTest
    @CsvSource({
            "aryansirohicricket10@gmail.com","hello","hey! how are you"
    })
    public void emailSenderTests(String to, String subject, String body){
        emailService.emailSender(to,subject,body);
    }
}
