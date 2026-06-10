package com.email_service.alexis.model;


import com.email_service.alexis.enums.EmailStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Table(name = "Email_logs")
@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String toEmail;

    private String subject;

    private Instant sentAt = Instant.now();

    @Enumerated(EnumType.STRING)
    private EmailStatus status;

    @Column(length = 2000)
    private String errorMessage;

}
