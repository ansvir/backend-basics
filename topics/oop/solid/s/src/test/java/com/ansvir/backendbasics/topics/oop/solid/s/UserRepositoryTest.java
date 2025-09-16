package com.ansvir.backendbasics.topics.oop.solid.s;

public class UserRepositoryTest {

    public static void main(String[] args) {
        User user = new User("Pavel", "pvl@gmail.com");
        UserRepository userRepository = new UserRepository();
        userRepository.save(user);
    }

}
