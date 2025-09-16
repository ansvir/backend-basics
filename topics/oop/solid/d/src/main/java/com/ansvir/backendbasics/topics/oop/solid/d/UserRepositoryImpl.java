package com.ansvir.backendbasics.topics.oop.solid.d;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public void save(User user) {
        System.out.println("User saved...");
    }

    @Override
    public void delete(User user) {
        System.out.println("User deleted...");
    }

}
