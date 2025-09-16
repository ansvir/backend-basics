package com.ansvir.backendbasics.topics.oop.solid.s;

// class for work with db, this class responsible for saving user to db
public class UserRepository {
    public void save(User user) {
        // there is go logic...
        System.out.println("User saved to database: " + user.getName());
    }
}
