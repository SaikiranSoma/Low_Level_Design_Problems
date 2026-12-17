import Entities.Inventory;
import Entities.Item;
import Enum.Coin;
import Machine.VendingMachine;

public class VendingMachineDemo {
    public static void main(String[] args) {
        VendingMachine bigbasket=new VendingMachine();
        bigbasket.addItem("A1","Diet coke", 25,3);
        bigbasket.addItem("A2","Mogu mogu",25,5);
        bigbasket.addItem("A3","Bingo",10,5);


        //select a product
        System.out.println("Selecting an diet coke");
        bigbasket.selectItem("A1");

        //inserting coinss
        System.out.println("Inserting coins");
        bigbasket.insertCoin(Coin.DIME);
        bigbasket.insertCoin(Coin.DIME);
        bigbasket.insertCoin(Coin.NICKEL);

        //Dispense the product
        System.out.println("Step 3 dispense item");
        bigbasket.dispense();

        System.out.println("Select another item");
        bigbasket.selectItem("A3");

        System.out.println("Insert more than needed");
        bigbasket.insertCoin(Coin.QUARTER);

        System.out.println("Dispense and return change");
        bigbasket.dispense();

    }
}
