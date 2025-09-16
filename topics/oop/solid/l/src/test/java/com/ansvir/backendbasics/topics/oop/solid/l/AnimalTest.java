package com.ansvir.backendbasics.topics.oop.solid.l;

public class AnimalTest {

    public static void main(String[] args) {
        Penguin penguin = new Penguin();
        penguin.swim();
        penguin.walk();
        Sparrow sparrow = new Sparrow();
        sparrow.fly();
        sparrow.walk();
        Bird bird = new Bird();
        bird.walk();
    }

}
