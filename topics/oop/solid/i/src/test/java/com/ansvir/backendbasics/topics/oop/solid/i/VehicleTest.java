package com.ansvir.backendbasics.topics.oop.solid.i;

public class VehicleTest {

    public static void main(String[] args) {
        Car car = new Car();
        car.ride();
        Ship ship = new Ship();
        ship.swim();
        Plane plane = new Plane();
        plane.fly();
        plane.ride();
    }

}
