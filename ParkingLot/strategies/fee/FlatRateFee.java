package strategies.fee;

import entities.ParkingTicket;

public class FlatRateFee implements FeeStrategy{

    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        long duration= parkingTicket.getExitTimestamp()-parkingTicket.getEntryTimestamp();
        return (duration/(1000*60*60))+1;
    }
}
