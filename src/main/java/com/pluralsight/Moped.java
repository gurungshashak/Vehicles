package com.pluralsight;

public class Moped extends Vehicles{
    public Moped(){
        super("Red",1,0,80);
    }

    public void umMop(){
        System.out.println("Moped is color " + this.getColor() + "\n" + "It can only use for " + this.numberOfPassengers + " passengers" +
                "\n" + "Has the cargo space of " + this.cargoCapacity + "\n" + "It has the fuel capacity of " + fuelCapacity);
    }


}
