package com.ansvir.backendbasics.topics.oop.gof.creational.abstractfactory;

public class SafariFactory implements AnimalFactory {

    @Override
    public Animal makeLion() {
        return new SafariLion();
    }

    @Override
    public Animal makeGiraffe() {
        return new SafariGiraffe();
    }

}
