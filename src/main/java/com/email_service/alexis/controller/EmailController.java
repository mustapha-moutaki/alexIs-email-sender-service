package com.email_service.alexis.controller;

import com.email_service.alexis.dto.EmailDtoRequest;
import com.email_service.alexis.service.IEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/emails")
public class EmailController {

    private final IEmailService emailService;

    @GetMapping("/send")
    public String sendWelcome(
    ) {

        return "Email service is up and running";
    }

    @PostMapping("/send")
    public String sendWelcome(
            @RequestBody EmailDtoRequest emailDtoRequest
    ) {
        emailService.sendEmail(emailDtoRequest);
        return "Email sent successfully";
    }
}