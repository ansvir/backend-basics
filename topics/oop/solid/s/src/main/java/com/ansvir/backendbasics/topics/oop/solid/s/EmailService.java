package com.ansvir.backendbasics.topics.oop.solid.s;

// class responsible for sending notifications (responsibility - sending emails)
class EmailService {
    public void sendNotification(User user) {
        // there is go logic...
        System.out.println("Email notification sent to: " + user.getEmail());
    }
}