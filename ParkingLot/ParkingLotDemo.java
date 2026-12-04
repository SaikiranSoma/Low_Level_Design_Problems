import entities.ParkingFloor;
import entities.ParkingSpot;
import entities.ParkingTicket;
import strategies.fee.VehicleBasedFeeStrategy;
import vehicle.Bike;
import vehicle.Car;
import vehicle.Vehicle;
import vehicle.VehicleSize;

import java.util.Optional;

public class ParkingLotDemo {
    public static void main(String[] args) {
            ParkingLot parkingLot= new ParkingLot();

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

            System.out.println("\n--Vehicle Entries---");
            floor1.displayAvailability();
            floor2.displayAvailability();

            Vehicle bike=new Bike("TS02EL0349");
            Vehicle car= new Car("TS21K12134");



            //3. Simulate another car entry (should go to floor 2)
            Vehicle car=new Bike("TS21B0563");
            Optional<ParkingTicket> car2TicketOpt= parkingLot.parkVehicle(car);
            //4. simulate a vehicle entry that fails (no available spots)
            Vehicle bike2=new Bike("AP15BG3704");
            Optional<ParkingTicket> bike2TicketOpt=parkingLot.parkVehicle(bike2);

            System.out.println("\n--Vehicle Exits--");

            if(car2TicketOpt.isPresent()){
                Optional<Double> feeopt=parkingLot.unparkVehicle(car.getLicenseNumber());
                feeopt.isPresent(fee-> System.out.printf("car $%.2f\n",fee));
            }


    }
}
