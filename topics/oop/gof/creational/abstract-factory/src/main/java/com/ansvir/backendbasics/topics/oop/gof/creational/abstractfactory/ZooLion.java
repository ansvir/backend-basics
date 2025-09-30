package com.ansvir.backendbasics.topics.oop.gof.creational.abstractfactory;

public class ZooLion implements Animal {
    @Override
    public void makeSound() {
        System.out.println("Zoo lion: Roar!");
    }
}
