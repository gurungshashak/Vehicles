package com.pluralsight;

public class Car extends Vehicles{
    protected String sedanOrSUV;

    public Car(String sedanOrSUV){
        super("Black",4,1,320);
        this.sedanOrSUV = sedanOrSUV;
    }

    public void umCar(){
        System.out.println("\nThe Car is color " + this.getColor() + "\n" + "It can only use for " + this.numberOfPassengers + " passengers" +
                "\n" + "Has the cargo space of " + this.cargoCapacity + "\n" + "It has the fuel capacity of " + fuelCapacity + "\n"
        + "The car is a " + this.sedanOrSUV);
    }
}
