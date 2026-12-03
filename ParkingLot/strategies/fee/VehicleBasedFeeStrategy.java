package strategies.fee;

import entities.ParkingTicket;
import vehicle.VehicleSize;

import java.util.Map;

public class VehicleBasedFeeStrategy implements FeeStrategy{

    private static final Map<VehicleSize, Double> HOURLY_RATES=Map.of(
            VehicleSize.LARGE,120.0,
            VehicleSize.MEDIUM,50.0,
            VehicleSize.SMALL,25.0
    );

    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long duration=parkingTicket.getExitTimestamp()- parkingTicket.getEntryTimestamp();
         long hours=(duration)/(1000*60*60)+1;
         return hours*HOURLY_RATES.get(parkingTicket.getVehicle().getSize());
    }
}
