import entities.ParkingFloor;
import entities.ParkingSpot;
import strategies.fee.VehicleBasedFeeStrategy;
import vehicle.VehicleSize;

public class ParkingLotDemo {
    public static void main(String[] args) {
            ParkingLot parkingLot= new ParkingLot();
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

            System.out.println();


    }
}
