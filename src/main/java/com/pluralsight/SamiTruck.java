package com.pluralsight;

public class SamiTruck extends Vehicles{
    protected boolean trailer;

    public SamiTruck(boolean trailer){
        super("White",2,100,600);
        this.trailer = trailer;
    }

    public void umSamiTruck(){
        System.out.println("\nThe SamiTruck is color " + this.getColor() + "\n" + "It can only use for " + this.numberOfPassengers + " passengers" +
                "\n" + "Has the cargo space of " + this.cargoCapacity + "\n" + "It has the fuel capacity of " + fuelCapacity + "\n"
                + "Dose it have a trailer?(T or F) " + this.trailer);
    }

}
