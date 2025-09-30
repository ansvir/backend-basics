package com.ansvir.backendbasics.topics.oop.gof.creational.singleton;

import java.util.List;

public class UserService {

    private static UserService instance;

    private UserService() {
    }

    // can add synchronized there to make singleton thread safe
    public static UserService getInstance() {
        if (instance == null) {
            instance = new UserService();
        }
        return instance;
    }

    public void save(User user) {
        System.out.println("Saved user: " + user.getName() + " with email: " + user.getEmail());
    }

}
