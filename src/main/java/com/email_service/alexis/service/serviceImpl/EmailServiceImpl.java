package com.email_service.alexis.service.serviceImpl;

import com.email_service.alexis.dto.EmailDtoRequest;
import com.email_service.alexis.enums.EmailStatus;
import com.email_service.alexis.model.EmailLog;
import com.email_service.alexis.repository.EmailLogRepository;
import com.email_service.alexis.service.IEmailService;

import jakarta.validation.constraints.Email;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmailServiceImpl implements IEmailService {

    private final JavaMailSender mailSender;
    private final EmailLogRepository emailLogRepository;
    private final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    public EmailServiceImpl(JavaMailSender mailSender, EmailLogRepository emailLogRepository) {
        this.mailSender = mailSender;
        this.emailLogRepository = emailLogRepository;
    }

    public void sendEmail(EmailDtoRequest request) {

        EmailLog emailLog = EmailLog.builder()
                .toEmail(request.getTo())
                .subject(request.getSubject())
                .status(EmailStatus.PENDING)
                .build();
        emailLogRepository.save(emailLog);
        logger.info("savinng the email log with id: {}", emailLog.getId());

        try{
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(request.getTo());
            message.setSubject(request.getSubject());
            message.setText(request.getBody());
            mailSender.send(message);
            emailLog.setStatus(EmailStatus.SENT);
            logger.info("Email sended with status sent");
        }catch (Exception e){
            emailLog.setStatus(EmailStatus.FAILED);
            emailLog.setErrorMessage(e.getMessage());

        }
        emailLogRepository.save(emailLog);
        logger.info("Email log with id: {} updated with status: {}", emailLog.getId(), emailLog.getStatus());
    }
}
