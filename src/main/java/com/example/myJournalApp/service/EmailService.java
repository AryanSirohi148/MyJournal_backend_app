package com.example.myJournalApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;  //Spring does not automatically create a JavaMailSender bean by default. Spring will create this bean only when mail configuration is provided in application.yml or application.properties.

    public void emailSender(String to, String subject, String body){
        try{
            SimpleMailMessage mail = new SimpleMailMessage();        //this represent our mail
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);
            javaMailSender.send(mail);

        }catch(Exception e){
            log.error("Exception while sending email: " + e);
        }
    }
}
