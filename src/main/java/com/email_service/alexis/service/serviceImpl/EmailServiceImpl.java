package com.email_service.alexis.service.serviceImpl;

import com.email_service.alexis.dto.EmailDtoRequest;
import com.email_service.alexis.service.IEmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements IEmailService {

    private final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    @Override
    public void sendEmail(EmailDtoRequest dto) {
            // Simulate sending an email by printing the details to the console
            logger.info("Sending email ...");
            logger.info("to: {}", dto.getTo());
            logger.info("Subject: {}", dto.getSubject());
            logger.info("Body: {}", dto.getBody());

    }
}
