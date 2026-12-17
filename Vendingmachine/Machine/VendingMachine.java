package Machine;

import Entities.Inventory;
import Entities.Item;
import State.IdleState;
import State.ItemSelectedState;
import Enum.Coin;
import State.VendingMachineState;

public class VendingMachine {

    private final static  VendingMachine INSTANCE=new VendingMachine();
    private final Inventory inventory=new Inventory();
    private int balance;
    private VendingMachineState currentVendingMachineState;
    private String selectedItemCode;

    public VendingMachine(){
        currentVendingMachineState=new IdleState(this);
    }

    public static VendingMachine getInstance(){
        return INSTANCE;
    }

    public void insertCoin(Coin coin){
        currentVendingMachineState.insertCoin(coin);
    }

    public Item addItem(String code, String name, int price, int quantity){
        Item item= new Item(code,name,price);
        inventory.addItem(code,item,quantity);
        return item;

    }
    public void setSelectedItem(String code) {
        this.selectedItemCode=code;
    }

    public void selectItem(String code){
        currentVendingMachineState.selectItem(code);
    }

    public void setState(VendingMachineState vendingMachineState) {
        this.currentVendingMachineState=vendingMachineState;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Item getSelectedItem() {
        return inventory.getItem(selectedItemCode);
    }

    public void addBalance(int value) {
        balance+=value;
    }

    public int getBalance() {
        return balance;
    }

    public void dispense(){
        currentVendingMachineState.dispenseItem();
    }
    public void dispenseItem() {
            Item item=inventory.getItem(selectedItemCode);
            if(balance>=item.getPrice()){
                inventory.reduceStock(selectedItemCode);
                balance-=item.getPrice();
                System.out.println("Dispensed item "+ item.getName());
                if(balance>0){
                    System.out.println("Returing the change "+balance);
                }
                if(balance==0){
                    System.out.println("Nothing to return");
                }
            }
            reset();
            setState(new IdleState(this));
    }

    public void refundBalance() {
        System.out.println("Refunding balance "+balance);
        balance=0;
    }

    public void reset() {
        selectedItemCode=null;
        balance=0;
    }
}
