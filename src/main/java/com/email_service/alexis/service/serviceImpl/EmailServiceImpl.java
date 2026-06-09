package com.email_service.alexis.service.serviceImpl;

import com.email_service.alexis.dto.EmailDtoRequest;
import com.email_service.alexis.service.IEmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements IEmailService {

    private final JavaMailSender mailSender;
    private final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    EmailServiceImpl(JavaMailSender javaMailSender){
        this.mailSender = javaMailSender;
    }

    @Override
    @Async
    public void sendEmail(EmailDtoRequest request)  {


        try{
            MimeMessage message = mailSender.createMimeMessage(); // we use mime mail message to add colors and templates we can use SimpleMailMessge for the text only
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(request.getTo());
            helper.setSubject(request.getSubject());
            String html = """
            <html>
                <body>
                    <h1>Welcome to Alexis 🚀</h1>
                    
                    <p>
                        Thank you for using our platform.
                    </p>

                    <p>
                        %s
                    </p>

                    <br>

                    <a href="https://alexis.com"
                       style="
                            background:#2563eb;
                            color:white;
                            padding:10px 20px;
                            text-decoration:none;
                            border-radius:6px;">
                        Visit Alexis
                    </a>
                </body>
            </html>
            """
                    .formatted(request.getBody());

            helper.setText(html, true);
            mailSender.send(message);
        }catch (MessagingException e){
            logger.error("Failed to send email to {}: {}", request.getTo(), e.getMessage());
        }

    }
}
