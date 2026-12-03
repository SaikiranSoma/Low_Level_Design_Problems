package strategies.parking;

import entities.ParkingFloor;
import entities.ParkingSpot;
import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FarthestFirstStrategy implements ParkingStrategy{

    @Override
    public Optional<ParkingSpot> findspot(List<ParkingFloor> floors, Vehicle vehicle) {
        List<ParkingFloor> reservedFloors=new ArrayList<>(floors);
        Collections.reverse(reservedFloors);

        for(ParkingFloor floor: reservedFloors){
            Optional<ParkingSpot> spot=floor.findAvailable(vehicle);
            if(spot.isPresent()){
                return spot;
            }
        }
        return Optional.empty();
    }
}
