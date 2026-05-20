package com.pluralsight;

import java.time.LocalDateTime;

public class Vehicle extends Asset {

    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String makeModel, int year, int odometer, String description, String dateAcquired, double originalCost){

        super(description, dateAcquired,originalCost);

        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    @Override
    public double getValue(){

        int carAge;
        LocalDateTime now = LocalDateTime.now();
        carAge = now.getYear() - this.year;

        double currentValue;

        if (carAge >= 0 && carAge <= 3){

            currentValue = this.originalCost - (this.originalCost * 0.03 * carAge);
        }
        else if (carAge >= 4 && carAge <= 6){

            currentValue = this.originalCost - (this.originalCost * 0.06 * carAge);
        }
        else if (carAge >= 7 && carAge <= 10){

            currentValue = this.originalCost - (this.originalCost * 0.08 * carAge);
        }
        else if (carAge > 10){

            currentValue = 1000.00;
        }
        else{

            currentValue = this.originalCost;
        }

        if (this.odometer > 100000 &&
                !this.makeModel.toLowerCase().contains("honda") &&
                !this.makeModel.toLowerCase().contains("toyota")) {

            currentValue *= 0.75;
        }

        return currentValue;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {

        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
}
