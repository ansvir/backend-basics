package com.ansvir.backendbasics.topics.oop.gof.creational.builder;

public class PizzaTest {

    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder("test", "ketchup", "mazarela")
                .addMushrooms()
                .addPepperoni()
                .build();

        System.out.println(pizza);

    }

}
