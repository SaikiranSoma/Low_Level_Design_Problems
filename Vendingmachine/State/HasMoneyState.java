package State;

import Enum.Coin;
import Machine.VendingMachine;

public class HasMoneyState extends VendingMachineState{


    HasMoneyState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void selectItem(String code) {
        System.out.println("Item already Selected");
    }

    @Override
    public void dispenseItem() {
            machine.setState(new DispensingState(machine));
            machine.dispenseItem();
    }

    @Override
    public void refund() {
            machine.refundBalance();
            machine.reset();
            machine.setState(new IdleState(machine));
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Already received suffient moeny");
    }
}
