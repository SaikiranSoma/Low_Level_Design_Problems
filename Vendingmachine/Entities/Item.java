package Entities;

public class Item {
    private String codeName;
    private String name;
    private int price;

    public Item(String codeName, String name, int price) {
        this.codeName = codeName;
        this.name = name;
        this.price = price;
    }

    public String getCodeName() {
        return codeName;
    }

    public void setCodeName(String codeName) {
        this.codeName = codeName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
