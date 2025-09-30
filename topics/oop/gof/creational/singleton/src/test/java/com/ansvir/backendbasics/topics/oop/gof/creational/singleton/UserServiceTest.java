package com.ansvir.backendbasics.topics.oop.gof.creational.singleton;

public class UserServiceTest {

    public static void main(String[] args) {
        // first call, new user service instance created
        UserService userService = UserService.getInstance();
        userService.save(new User("John Doe", "test@mail.com"));

        // somewhere another call. The same instance retrieved
        UserService userService2 = UserService.getInstance();
        userService2.save(new User("Oleg Shamkov", "test2@mail.com"));
    }

}
