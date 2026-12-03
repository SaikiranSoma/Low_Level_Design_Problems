package strategies.parking;

import entities.ParkingFloor;
import entities.ParkingSpot;
import vehicle.Vehicle;

import java.util.*;
import java.util.Optional;

public interface ParkingStrategy {
    Optional<ParkingSpot> findspot(List<ParkingFloor> floor, Vehicle vehicle);
}
