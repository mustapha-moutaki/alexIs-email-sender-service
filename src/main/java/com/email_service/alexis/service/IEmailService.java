package com.email_service.alexis.service;

import com.email_service.alexis.dto.EmailDtoRequest;

public interface IEmailService {
    void sendEmail(EmailDtoRequest dto);
}
