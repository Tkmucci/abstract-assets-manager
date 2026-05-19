package com.pluralsight;

import java.util.ArrayList;

public class Main {

    static ArrayList<Asset> assets = new ArrayList<>();

    public static void main(String[] args) {

        addHouses();
        addVehicles();

        for (Asset asset : assets) {
            System.out.println(asset.getDescription());
        }
    }

    //my new improved addHouses() method to add new houses to the list of houses
    static void addHouses() {

        House myHouse = new House(

                "My first House",
                "01-02-2020",
                475215.99,
                "123 Main St, Dallas, TX, 71234",
                1,
                2700,
                12
        );

        assets.add(myHouse);
    }

    //my new improved addVehicle() method to add new vehicle to the list of vehicles
    static void addVehicles() {

        Vehicle myVehicle = new Vehicle(

                "My first Vehicle",
                2025,
                20,
                "Chevrolet Trax",
                "08-01-2025",
                33789.99
        );

        assets.add(myVehicle);
    }

}