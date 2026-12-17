import entities.ParkingFloor;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategies.fee.VehicleBasedFeeStrategy;
import vehicle.*;

import java.util.Optional;

public class ParkingLotDemo {
    public static void main(String[] args) {
            ParkingLot parkingLot= ParkingLot.getInstance();

            //1. Intialize the parking lot with floors and spots
            ParkingFloor floor1=new ParkingFloor(1);
            floor1.addSpot(new ParkingSpot("F1-M1", VehicleSize.MEDIUM));
            floor1.addSpot(new ParkingSpot("F1-S1",VehicleSize.SMALL));
            floor1.addSpot(new ParkingSpot("F1-L1",VehicleSize.LARGE));

            ParkingFloor floor2=new ParkingFloor(2);
            floor2.addSpot(new ParkingSpot("F2-M1",VehicleSize.MEDIUM));
            floor2.addSpot(new ParkingSpot("F2-M2",VehicleSize.MEDIUM));

            parkingLot.addFloor(floor1);
            parkingLot.addFloor(floor2);

            parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());

            // 2. simulate vehicle entries
            System.out.println("\n--Vehicle Entries---");
            floor1.displayAvailability();
            floor2.displayAvailability();

            Vehicle bike=new Bike("TS02EL0349");
            Vehicle car= new Car("TS21K12134");
            Vehicle truck=new Truck("TG21Z45690");

            Optional<ParkingTicket> biketicket= parkingLot.parkVehicle(bike);
            Optional<ParkingTicket> carTicket=parkingLot.parkVehicle(car);
            Optional<ParkingTicket> truckTicket=parkingLot.parkVehicle(truck);


            System.out.println("\n-- Availability after parking --");
            floor1.displayAvailability();
            floor2.displayAvailability();


            //3 Simulate another car entry (should go to floor 2)
            Vehicle car2=new Car("TS21B5666");
            Optional<ParkingTicket> car2TicketOpt=parkingLot.parkVehicle(car2);

            //4.simulate a vehicle entry that fails (no available spots)
            Vehicle bike2=new Bike("AP1BG3704");
            Optional<ParkingTicket> failedBikeTicket=parkingLot.parkVehicle(bike2);

            System.out.println("\n--- Vehicle exits ---");

            if(car2TicketOpt.isPresent()){
                    Optional<Double> feeopt=parkingLot.unparkVehicle(car.getLicenseNumber());
                    feeopt.ifPresent(fee-> System.out.printf("car unpaked $%.2f\n",fee));
            }





    }
}
