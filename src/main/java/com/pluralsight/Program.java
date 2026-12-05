package com.pluralsight;

public class Program {

    public static void main(String[] args) {

        Moped slowRide = new Moped("Red", 1, 0, 5);

        Car familyCar = new Car("Blue", 5, 10, 15);

        SemiTruck truck = new SemiTruck("White", 2, 1000, 150);

        Hovercraft hovercraft = new Hovercraft("Black", 4, 200, 20);

        System.out.println("Moped Color: " + slowRide.getColor());

        System.out.println("Car Color: " + familyCar.getColor());

        System.out.println("Truck Color: " + truck.getColor());

        System.out.println("Hovercraft Color: " + hovercraft.getColor());
    }
}