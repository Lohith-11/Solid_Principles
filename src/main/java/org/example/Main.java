package org.example;

import org.example.dip.EmailService;
import org.example.dip.NotificationManager;
import org.example.dip.NotificationService;
import org.example.isp.MultiFunctionPrinter;
import org.example.lsp.Bird;
import org.example.lsp.Ostrich;
import org.example.lsp.Sparrow;
import org.example.ocp.AreaCalculator;
import org.example.ocp.Circle;
import org.example.ocp.Rectangle;
import org.example.ocp.Shape;
import org.example.srp.User;
import org.example.srp.UserPrinter;
import org.example.srp.UserRepository;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // SRP
        User user = new User("John");
        new UserRepository().save(user);
        new UserPrinter().print(user);

        // OCP
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        AreaCalculator calculator = new AreaCalculator();
        System.out.println("Circle Area: " + calculator.calculate(circle));
        System.out.println("Rectangle Area: " + calculator.calculate(rectangle));

        // LSP
        Bird sparrow = new Sparrow();
        sparrow.eat();

        Bird ostrich = new Ostrich();
        ostrich.eat();

        // ISP
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print();
        mfp.scan();

        // DIP
        NotificationService emailService = new EmailService();
        NotificationManager manager = new NotificationManager(emailService);
        manager.notifyUser("Welcome to SOLID Principles!");
    }
}