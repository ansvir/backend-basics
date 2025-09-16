package com.ansvir.backendbasics.topics.oop.solid.s;

public class EmailServiceTest {

    public static void main(String[] args) {
        User user = new User("Pavel", "pvl@gmail.com");
        EmailService emailService = new EmailService();
        emailService.sendNotification(user);
    }

}
