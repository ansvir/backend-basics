package com.ansvir.backendbasics.topics.oop.solid.d;

public class UserServiceTest {

    public static void main(String[] args) {
        // assuming we have somewhere this code that controls creating new implementations of base interface
        Container container = new Container();
        container.addRepo(new UserRepositoryImpl());

        // assuming we have some client that is injected with "container"
        // and assuming we have one and exactly one impl in our container
        UserRepository userRepository = container.getRepos().getFirst();
        UserService userService = new UserService(userRepository);
        userService.create(new User("name", "test@mail.com"));
        userService.remove(new User("name1", "test1@mail.com"));
    }

}
