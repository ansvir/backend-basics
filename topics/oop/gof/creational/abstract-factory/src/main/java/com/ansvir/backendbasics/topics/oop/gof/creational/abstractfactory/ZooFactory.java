package com.ansvir.backendbasics.topics.oop.gof.creational.abstractfactory;

public class ZooFactory implements AnimalFactory {

    @Override
    public Animal makeLion() {
        return new ZooLion();
    }

    @Override
    public Animal makeGiraffe() {
        return new ZooGiraffe();
    }

}
