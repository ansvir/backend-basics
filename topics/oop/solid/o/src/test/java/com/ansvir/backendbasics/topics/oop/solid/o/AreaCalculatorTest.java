package com.ansvir.backendbasics.topics.oop.solid.o;

class AreaCalculatorTest {

    public static void main(String[] args) {
        System.out.println(calculateTotalArea(new Circle(1.0), new Rectangle(1.0, 1.0)));
    }

    private static double calculateTotalArea(Shape ...shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.calculateArea(); // Вызываем метод интерфейса
        }
        return totalArea;
    }

}