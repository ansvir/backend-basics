package com.ansvir.backendbasics.topics.oop.solid.i;

public class Car implements CanRide {
    @Override
    public void ride() {
        System.out.println("Car rides...");
    }
}
