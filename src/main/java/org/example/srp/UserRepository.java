package org.example.srp;

public class UserRepository {
    public void save(User user) {
        System.out.println("User saved: " + user.getName());
    }
}
