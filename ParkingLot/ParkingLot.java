import entities.ParkingFloor;

import java.util.*;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

import entities.ParkingFloor;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategies.fee.FeeStrategy;
import strategies.fee.FlatRateFee;
import strategies.parking.BestFitStrategy;
import strategies.parking.ParkingStrategy;
import vehicle.Vehicle;

public class ParkingLot {
    // 1. add parking spots
    // 2. add parking floors[]
    //3. adding vehicles
    // 4. adding pakring spots on parking floor
    // 5 parking a vehilce in parking spot []
    /// 6. unparking vehicles[]
    //  finding available spots in floor
    // finding spots in overall lot
    // park vehicles
    // unpark vehicles

    private static  ParkingLot instance;
    private final List<ParkingFloor> floors=new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets;
    private FeeStrategy feeStrategy;
    private ParkingStrategy parkingStrategy;

    private ParkingLot(){
        this.feeStrategy=new FlatRateFee();
        this.parkingStrategy=new BestFitStrategy();
        this.activeTickets=new ConcurrentHashMap<>();
    }

    public static synchronized ParkingLot getInstance(){
        if(instance==null){
            instance=new ParkingLot();
        }
        return instance;
    }

    // adding floors

    public void addFloor(ParkingFloor floor){
        floors.add(floor);
    }
    public void setFeeStrategy(FeeStrategy feeStrategy){
        this.feeStrategy=feeStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy){
        this.parkingStrategy=parkingStrategy;
    }

    public Optional<ParkingTicket> parkVehicle(Vehicle vehicle){
        // add vehicle to spot
        // add vehicle in parking floor
        // set time for ticket

        // take and optional of type parking spot and get an aavaible spot
        // set ticket as note the time it has entry to the lot
        // return ticket
        Optional<ParkingSpot> availableSpot=parkingStrategy.findspot(floors,vehicle);
        if(availableSpot.isPresent()){
            ParkingSpot spot=availableSpot.get();
            spot.parkVehicle(vehicle);
            ParkingTicket ticket=new ParkingTicket(vehicle,spot);
            activeTickets.put(vehicle.getLicenseNumber(), ticket);
            System.out.printf("%s parked at %s. Ticket: %s\n", vehicle.getLicenseNumber(),spot.getSpotId(),ticket.getTicketId());
            return Optional.of(ticket);

        }
        System.out.println("No Available spots for "+vehicle.getLicenseNumber());
        return Optional.empty();
    }

    public Optional<Double> unparkVehicle(String licenseNumber){
        ParkingTicket ticket=activeTickets.remove(licenseNumber);
        if(ticket==null){
            System.out.println("Ticket not found");
            return Optional.empty();
        }
        ticket.setExitTimestamp();
        ticket.getSpot().unparkVehicle();
        Double fee=feeStrategy.calculateFee(ticket);
        return Optional.of(fee);
    }


}
