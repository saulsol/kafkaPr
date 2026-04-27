package com.example.emailsendproducer.controller;

import com.example.emailsendproducer.dto.SendEmailRequestDto;
import com.example.emailsendproducer.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/emails")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<String> sendEmail(@RequestBody SendEmailRequestDto requestDto){
        emailService.sendEmail(requestDto);
        return ResponseEntity.ok("Email sent successfully");
    }
}
