package com.ansvir.backendbasics.topics.oop.gof.creational.builder;

import java.util.Comparator;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        User user = new User(1L, "Den");
        User user2 = new User(2L, "John");
        User user3 = new User(3L, "Benjamin");
        Stream<User> users = Stream.of(user, user2, user3);
        users.sorted(new Comparator<User>() {

            @Override
            public int compare(User o1, User o2) {
                return o1.getName().compareTo(o2.getName());
            }
        }).forEach(u -> System.out.println(u.getName()));
        Stream<User> users2 = Stream.of(user, user2, user3);
        users2.sorted((o1, o2) -> o1.getName().compareTo(o2.getName()))
                .forEach(u -> System.out.println(u.getName()));
    }
}
