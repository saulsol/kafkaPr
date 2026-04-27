package com.example.emailsendproducer.service;

import com.example.emailsendproducer.dto.SendEmailRequestDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    // 제네릭 안의 타입 : <메세지의 key 타입, 메세지의 value 타입>
    private final KafkaTemplate<String, String> kafkaTemplate;


    public EmailService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendEmail(SendEmailRequestDto requestDto) {
        EmailSendMessage emailSendMessage = new EmailSendMessage(
                requestDto.getFrom(),
                requestDto.getTo(),
                requestDto.getSubject(),
                requestDto.getBody()
        );

        this.kafkaTemplate.send("email.send", toJsonString(emailSendMessage));
    }

    private String toJsonString(Object object) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            String message = objectMapper.writeValueAsString(object);
            return message;
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Json 직렬화 실패");
        }
    }

    // java plain object
    public static class EmailSendMessage {

        private String from;
        private String to;
        private String subject;
        private String body;

        public EmailSendMessage(String from, String to, String subject, String body) {
            this.from = from;
            this.to = to;
            this.subject = subject;
            this.body = body;
        }

        public String getFrom() {
            return from;
        }

        public String getTo() {
            return to;
        }

        public String getSubject() {
            return subject;
        }

        public String getBody() {
            return body;
        }
    }
}
