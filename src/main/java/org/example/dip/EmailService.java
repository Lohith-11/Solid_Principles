package org.example.dip;

import jakarta.annotation.PostConstruct;
import org.example.customannotation.ExecutionTime;
import org.springframework.stereotype.Component;

public class EmailService implements NotificationService {

    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
