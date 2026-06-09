package com.email_service.alexis.service;

import com.email_service.alexis.dto.EmailDtoRequest;
import jakarta.mail.MessagingException;

public interface IEmailService {
    public void sendEmail(EmailDtoRequest request) ;
}
