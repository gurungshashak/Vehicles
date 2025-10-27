package com.pluralsight;

public class Hovercraft extends Vehicles{
    protected String landOrWater;

    public Hovercraft(String landOrWater){
        super("Pink",4,2,150);
        this.landOrWater = landOrWater;
    }

    public void umHovercraft(){
        System.out.println("\nThe Hovercraft is color " + this.getColor() + "\n" + "It can only use for " + this.numberOfPassengers + " passengers" +
                "\n" + "Has the cargo space of " + this.cargoCapacity + "\n" + "It has the fuel capacity of " + fuelCapacity + "\n"
                + "Is the HoverCraft on land or water?" + this.landOrWater);
    }
}
