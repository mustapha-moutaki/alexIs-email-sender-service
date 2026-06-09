package com.email_service.alexis.controller;

import com.email_service.alexis.dto.EmailDtoRequest;
import com.email_service.alexis.service.IEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/emails")
public class EmailController {

    private final IEmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(
            @Valid
            @RequestBody EmailDtoRequest emailDtoRequest
    ) {
        emailService.sendEmail(emailDtoRequest);
        return ResponseEntity.ok("Email sent successfully");
    }
}