package entities;

import vehicle.Vehicle;
import vehicle.VehicleSize;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ParkingFloor{
    // list of parking spots
    // int parkingfloor id
    // methods
    // get vacant spots
    //park the vehicle
    //unpark vehicle
    private final int floorNumber;
    private final Map<String, ParkingSpot> spots;

    public ParkingFloor(int floorNumber, Map<String, ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }

    public synchronized Optional<ParkingSpot> findAvailable(Vehicle vehicle){
        return spots.values().stream()
                .filter(spot ->!spot.isAvailable()&&spot.canFitVehicle(vehicle))
                .sorted(Comparator.comparing(ParkingSpot::getSpotSize))
                .findFirst();
    }


    public void displayAvailability(){
        System.out.printf(" -- Floor %d Availability--\n " ,floorNumber);
        Map<VehicleSize, Long> availableCounts=spots.values().stream()
                .filter(spot-> !spot.isAvailable())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for(VehicleSize size:VehicleSize.values()){
            System.out.printf("%s spots: %d \n", size,availableCounts.getOrDefault(size,0L));
        }


    }
}
