package com.pluralsight;

public class main {

    static House myHouse = new House("","",0.00,"",0,0,0);
    static Vehicle myVehicle = new Vehicle("",0,0,"","",0.00);

    public static void main(String[] args) {

        houses();

    }

    public static void houses(){

        myHouse.setDescription("New Home with 3 bedrooms, 4 bathrooms, 2 story");
        myHouse.setDateAcquired("01-02-2020");
        myHouse.setOriginalCost(475215.99);
        myHouse.setAddress("123 Main St, Dallas,Tx, 71234");
        myHouse.setCondition(1);
        myHouse.setSquareFoot(2700);
        myHouse.setLotSize(12);

        System.out.printf("""
                \nDescription: %s
                D.O.P: %s
                Original Cost: %.2f
                Address: %s
                Condition: %d
                Square Footage: %d sq.feet
                Lot Size: %d
                """
        ,myHouse.getDescription()
        ,myHouse.getDateAcquired()
        ,myHouse.getOriginalCost()
        ,myHouse.getAddress()
        ,myHouse.getCondition()
        ,myHouse.getSquareFoot()
        ,myHouse.getLotSize());
    }

}
