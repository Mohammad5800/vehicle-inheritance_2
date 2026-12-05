package com.pluralsight;

public class Program {

    public static void main(String[] args) {

        Moped slowRide = new Moped();
        slowRide.setColor("Red");
        slowRide.setFuelCapacity(5);

        Car familyCar = new Car();
        familyCar.setColor("Blue");
        familyCar.setFuelCapacity(15);

        SemiTruck truck = new SemiTruck();
        truck.setColor("White");
        truck.setFuelCapacity(100);

        Hovercraft hovercraft = new Hovercraft();
        hovercraft.setColor("Black");
        hovercraft.setFuelCapacity(20);

        System.out.println("Moped Color: " + slowRide.getColor());
        System.out.println("Car Color: " + familyCar.getColor());
        System.out.println("Truck Color: " + truck.getColor());
        System.out.println("Hovercraft Color: " + hovercraft.getColor());
    }
}