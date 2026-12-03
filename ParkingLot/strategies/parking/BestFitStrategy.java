package strategies.parking;

import entities.ParkingFloor;
import entities.ParkingSpot;
import vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class BestFitStrategy implements ParkingStrategy{

    @Override
    public Optional<ParkingSpot> findspot(List<ParkingFloor> floor, Vehicle vehicle) {
        Optional<ParkingSpot> bestSpot=Optional.empty();

        for(ParkingFloor parkingFloor:floor){
            Optional<ParkingSpot> spotonthisFloor=parkingFloor.findAvailable(vehicle);

            if(spotonthisFloor.isPresent()){
                if(bestSpot.isEmpty()){
                    bestSpot=spotonthisFloor;
                }else{
                    if(spotonthisFloor.get().getSpotSize().ordinal()<bestSpot.get().getSpotSize().ordinal()){
                        bestSpot=spotonthisFloor;
                    }
                }
            }
        }
        return bestSpot;
    }
}
