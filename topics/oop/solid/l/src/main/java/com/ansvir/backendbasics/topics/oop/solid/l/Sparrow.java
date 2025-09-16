package com.ansvir.backendbasics.topics.oop.solid.l;

// sparrow is a bird and can fly
public class Sparrow extends Bird implements CanFly {

    @Override
    public void fly() {
        System.out.println("Sparrow flies...");
    }

}
