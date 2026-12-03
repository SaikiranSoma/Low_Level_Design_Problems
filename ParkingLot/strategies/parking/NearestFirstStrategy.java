package strategies.parking;

import entities.ParkingFloor;
import entities.ParkingSpot;
import vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class NearestFirstStrategy implements ParkingStrategy{

    @Override
    public Optional<ParkingSpot> findspot(List<ParkingFloor> floor, Vehicle vehicle) {
        for (ParkingFloor parkingFloor: floor)
        {
            Optional<ParkingSpot> spot1= parkingFloor.findAvailable(vehicle);
            if(spot1.isPresent()){
                return spot1;
            }
        }
        return Optional.empty();
    }
}
