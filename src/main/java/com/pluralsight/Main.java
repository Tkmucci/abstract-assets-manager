package com.pluralsight;

import java.util.ArrayList;

public class Main {

    static ArrayList<Asset> assets = new ArrayList<>();

    public static void main(String[] args) {

        addHouses();
        addVehicles();
        addCash();

        int counter = 1;
        int houseCounter = 1;
        int vehicleCounter = 1;
        int cashCounter = 1;
        double myNetworth = 0;

        System.out.println("\nAsset Description: ");

        for (Asset asset : assets) {

            if (asset instanceof House house) {

                if ( houseCounter == 1) {
                    System.out.println("\nHouses");
                }
                System.out.printf("""
                        %s. %s
                           Acquired on:  %s
                           At a cost of: $%.2f
                           Current Value: $%.2f
                           Address: %s
                        """
                        ,houseCounter
                        ,house.getDescription()
                        ,house.getDateAcquired()
                        ,house.getOriginalCost()
                        ,house.getValue()
                        ,house.getAddress()
                );
                //houseCounter + ". " + house.getDescription() + " Acquired on " + house.getDateAcquired() + " At a cost of $"+ house.getOriginalCost()
                houseCounter++;

            }

            if (asset instanceof Vehicle vehicle) {

                if ( vehicleCounter == 1) {
                    System.out.println("\nVehicles");
                }
                System.out.printf("""
                        %s. %s
                           Acquired on:  %s
                           At a cost of: $%.2f
                           Current Value: $%.2f
                           Make/Model: %s
                        """
                        ,vehicleCounter
                        ,vehicle.getDescription()
                        ,vehicle.getDateAcquired()
                        ,vehicle.getOriginalCost()
                        ,vehicle.getValue()
                        ,vehicle.getMakeModel()
                );
                //System.out.println(vehicleCounter + ". " + vehicle.getDescription() + " Acquired on " + vehicle.getDateAcquired() + " At a cost of $" + vehicle.getOriginalCost());
                vehicleCounter++;
            }
            if (asset instanceof Cash cash) {

                System.out.println("\nCash Entries");

                System.out.printf("""
                        %s. %s
                           Acquired on:  %s
                           Current Value: $%.2f
                        """
                        ,cashCounter
                        ,cash.getDescription()
                        ,cash.getDateAcquired()
                        ,cash.getValue()
                );

            }

            myNetworth += asset.getValue();
            counter++;
        }
        System.out.printf("""
                \nTotal assets: %s
                Net worth: $%.2f
                """
                ,counter - 1
                ,myNetworth
        );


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

        House myHouse2 = new House(
                "Beach House",
                "01-02-2025",
                475215.99,
                "123 Main St, Houston, TX, 89975",
                4,
                2700,
                12
        );

        assets.add(myHouse);
        assets.add(myHouse2);
    }

    //my new improved addVehicle() method to add new vehicle to the list of vehicles
    static void addVehicles() {

        Vehicle myVehicle = new Vehicle(

                "Chevrolet Trax",
                2025,
                20,
                "My first Vehicle",
                "08-01-2025",
                33789.99
        );

        Vehicle myVehicle2 = new Vehicle(
                "Ford Escape",
                2018,
                50000,
                "lil Bro's car",
                "08-01-2023",
                31254.98
        );

        assets.add(myVehicle);
        assets.add(myVehicle2);
    }

    static void addCash() {

        Cash money = new Cash(
                "Cash in my coat",
                "01-17-2002",
                95000
        );

        assets.add(money);
    }

}