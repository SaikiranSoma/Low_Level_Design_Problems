package State;
import Enum.Coin;
import Machine.VendingMachine;

public abstract class VendingMachineState {
    VendingMachine machine;

    VendingMachineState(VendingMachine machine){
        this.machine=machine;
    }

    public abstract void selectItem(String code);
    public abstract void insertCoin(Coin coin);
    public abstract void dispenseItem();
    public abstract void refund();
}
