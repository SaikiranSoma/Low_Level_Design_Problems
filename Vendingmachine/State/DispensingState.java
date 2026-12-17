package State;
import Enum.Coin;
import Machine.VendingMachine;

public class DispensingState extends VendingMachineState{
    DispensingState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void selectItem(String code) {
        System.out.println("Item already selected");
    }

    @Override
    public void dispenseItem() {
//        System.out.println("Dispensing the item "+ machine.getSelectedItem());
    }

    @Override
    public void refund() {
        System.out.println("Currently in progress, refund wil be provided");
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("currently dispensing the items");
    }
}
