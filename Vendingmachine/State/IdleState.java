package State;
import Enum.Coin;
import Machine.VendingMachine;

public class IdleState extends VendingMachineState{


   public IdleState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void selectItem(String code) {
        if(!machine.getInventory().isAvailable(code)){
            System.out.println("Item Not Avialable");
            return;
        }
        machine.setSelectedItem(code);
        machine.setState(new ItemSelectedState(machine));
        System.out.println("Item selected :"+code);
    }

    @Override
    public void dispenseItem() {
        System.out.println("No item has been selected ");
    }

    @Override
    public void refund() {
        System.out.println("No item has selected to refund");
    }

    @Override
    public void insertCoin(Coin coin) {
        System.out.println("Please select an item before insertingv!!");
    }
}
