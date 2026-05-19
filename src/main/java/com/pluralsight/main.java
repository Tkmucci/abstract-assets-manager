package com.pluralsight;

import java.util.ArrayList;

public class main {

    static House myHouse = new House("","",0.00,"",0,0,0);
    static House myHouse2 = new House("","",0.00,"",0,0,0);
    static Vehicle myVehicle = new Vehicle("",0,0,"","",0.00);
    static Vehicle myVehicle2 = new Vehicle("",0,0,"","",0.00);
    static ArrayList<Asset> assets = new ArrayList<>();

    public static void main(String[] args) {

        houses();
        assets.add(myHouse);
        assets.add(myHouse2);

        vehicles();
        assets.add(myVehicle);
        assets.add(myVehicle2);

        for (Asset myAssets : assets){

            if (myAssets instanceof House){

                //myHouse = (House) myAssets;
                System.out.println(myAssets.getDescription());

            }
            if (myAssets instanceof Vehicle){

                myVehicle = (Vehicle) myAssets;
                System.out.println(myAssets.getDescription());
            }

        }

    }

    static void houses(){

        myHouse.setDescription("My first House");
        myHouse.setDateAcquired("01-02-2020");
        myHouse.setOriginalCost(475215.99);
        myHouse.setAddress("123 Main St, Dallas,Tx, 71234");
        myHouse.setCondition(1);
        myHouse.setSquareFoot(2700);
        myHouse.setLotSize(12);

        myHouse2.setDescription("Beach House");
        myHouse2.setDateAcquired("01-02-2025");
        myHouse2.setOriginalCost(255789.99);
        myHouse2.setAddress("123 Main St, Houston,Tx, 89975");
        myHouse2.setCondition(1);
        myHouse2.setSquareFoot(2700);
        myHouse2.setLotSize(12);

//        System.out.printf("""
//                \nDescription: %s
//                D.O.P: %s
//                Original Cost: %.2f
//                Address: %s
//                Condition: %d
//                Square Footage: %d sq.feet
//                Lot Size: %d
//                """
//        ,myHouse.getDescription()
//        ,myHouse.getDateAcquired()
//        ,myHouse.getOriginalCost()
//        ,myHouse.getAddress()
//        ,myHouse.getCondition()
//        ,myHouse.getSquareFoot()
//        ,myHouse.getLotSize());
    }

    static void vehicles(){

        //1st vehicle
        myVehicle.setMakeModel("Chevrolet Trax");
        myVehicle.setYear(2025);
        myVehicle.setOdometer(20);
        myVehicle.setDescription("My first Vehicle");
        myVehicle.setDateAcquired("08-01-2025");
        myVehicle.setOriginalCost(33789.99);

        //2nd vehicle
        myVehicle2.setMakeModel("Ford Escape");
        myVehicle2.setYear(2018);
        myVehicle2.setOdometer(50000);
        myVehicle2.setDescription("lil Bro's car");
        myVehicle2.setDateAcquired("08-01-2023");
        myVehicle2.setOriginalCost(31254.98);

    }

}
