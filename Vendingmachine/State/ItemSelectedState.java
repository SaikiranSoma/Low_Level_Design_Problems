package State;

import Enum.Coin;
import Machine.VendingMachine;

public class ItemSelectedState extends VendingMachineState{
    ItemSelectedState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void selectItem(String code) {
        System.out.println("Item already Selected");
    }

    @Override
    public void dispenseItem() {
        System.out.println("Insert sufficient money");
    }

    @Override
    public void refund() {
        System.out.println("Can be refunded after dispensing only");
    }

    @Override
    public void insertCoin(Coin coin) {
        machine.addBalance(coin.getValue());
        System.out.println("Coin inserted : "+coin.getValue());
        int price=machine.getSelectedItem().getPrice();
        if(machine.getBalance()>=price){
            System.out.println("Sufficient money has received");
            machine.setState(new HasMoneyState(machine));
        }
    }
}
