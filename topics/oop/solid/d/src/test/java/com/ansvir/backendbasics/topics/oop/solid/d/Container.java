package com.ansvir.backendbasics.topics.oop.solid.d;

import java.util.ArrayList;
import java.util.List;

public class Container {

    private final List<UserRepository> repos = new ArrayList<>();

    public void addRepo(UserRepository userRepository) {
        this.repos.add(userRepository);
    }

    public List<UserRepository> getRepos() {
        return repos;
    }

}
