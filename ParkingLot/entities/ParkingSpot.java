package entities;

import vehicle.Vehicle;
import vehicle.VehicleSize;

public class ParkingSpot {
    //1. parking spot id
    //2. isavailable
    //3. fee
    //4. parking

    private String spotId;
    private boolean isAvailable;
    private Vehicle parkedvehicle;
    private final VehicleSize spotSize;


    public ParkingSpot(String spotId, boolean isAvailable, Vehicle parkedvehicle, VehicleSize spotSize) {
        this.spotId = spotId;
        this.isAvailable = false;
        this.parkedvehicle = null;
        this.spotSize = spotSize;
    }


    public String getSpotId() {
        return spotId;
    }

    public synchronized boolean isAvailable() {
        return !isAvailable;
    }

    public Vehicle getParkedvehicle() {
        return parkedvehicle;
    }

    public VehicleSize getSpotSize() {
        return spotSize;
    }

    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedvehicle=vehicle;
        this.isAvailable=true;
    }

    public synchronized void unparkVehicle(){
        this.parkedvehicle=null;
        this.isAvailable=false;
    }

    public boolean canFitVehicle(Vehicle vehicle){
        if(isAvailable) return false;
        switch (vehicle.getSize()){
            case LARGE:
                return spotSize==VehicleSize.LARGE;

            case SMALL:
                return spotSize==VehicleSize.SMALL;
            case MEDIUM:
                return spotSize==VehicleSize.MEDIUM;
            default:
                return true;
        }
    }
}
