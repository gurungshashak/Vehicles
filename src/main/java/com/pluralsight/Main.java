package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Vehicles vehicles = new Vehicles("",1,0,3);
        Moped moped = new Moped();
        moped.umMop();

        Car car = new Car("Sadean");
        car.umCar();

        SamiTruck sami = new SamiTruck(true);
        sami.umSamiTruck();

        Hovercraft hovercraft = new Hovercraft("Land");
        hovercraft.umHovercraft();
    }
}
