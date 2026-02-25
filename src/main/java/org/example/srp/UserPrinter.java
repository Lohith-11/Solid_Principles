package org.example.srp;

import jakarta.annotation.PostConstruct;
import org.example.customannotation.ExecutionTime;
import org.springframework.stereotype.Component;


public class UserPrinter {
    public void print(User user) {

        System.out.println("User name: " + user.getName());
    }
}
