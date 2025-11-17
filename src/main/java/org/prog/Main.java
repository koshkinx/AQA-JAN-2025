package org.prog;

public class Main {
    public static void main(String[] args) {
        Car carOne = new Car();
        Car carTwo = new Car();
        int i = 10;
        plus(i);
        System.out.println();
        carOne.color = "red";
        carTwo.color = "blue";
        carOne.goTo();
        paintCar(carTwo,"серобуомалиновая");
        carTwo.goTo();
        /*System.out.println("Car 1 color " + carOne.color);
        System.out.println("Car 2 color " + carTwo.color);*/
    }
    public static void plus(int i){
        i+= 100;
    }
    public static void  paintCar(Car carToPaint, String color){
        carToPaint.color = color;
    }
}
