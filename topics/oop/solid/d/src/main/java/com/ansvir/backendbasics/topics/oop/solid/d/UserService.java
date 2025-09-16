package com.ansvir.backendbasics.topics.oop.solid.d;

public class UserService {

    public UserRepository userRepository;

    // key of dependency inversion there
    // we don't need UserService force call this.userRepository = new UserRepositoryImpl()
    // to not delegate him internal behaviour of user repository
    // instead we delegate it to some dependency injection framework
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void create(User user) {
        userRepository.save(user);
    }

    public void remove(User user) {
        userRepository.delete(user);
    }

}
