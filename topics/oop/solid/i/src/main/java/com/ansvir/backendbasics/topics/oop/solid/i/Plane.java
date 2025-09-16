package com.ansvir.backendbasics.topics.oop.solid.i;

public class Plane implements CanRide, CanFly {
    @Override
    public void ride() {
        System.out.println("Plane rides...");
    }

    @Override
    public void fly() {
        System.out.println("Plane flies...");
    }
}
