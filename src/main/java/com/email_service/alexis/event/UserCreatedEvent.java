package com.email_service.alexis.event;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreatedEvent {

    private String email;
    private String username;
    private String adminEmail;
}
