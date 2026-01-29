package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String itemName;
    private double itemCost;
    private int quantity;
    
    public ShoppingCartItem() {
        itemName = "Nothing";
        itemCost = 0;
        quantity = 0;
    }
    public ShoppingCartItem(String itemName, double itemCost, int quantity) {
        this.itemName = itemName;
        this.itemCost = itemCost;
        this.quantity = quantity;
    }
    
    public void cartToString() {
        System.out.println("You have "+quantity+" of "+itemName+" for "+itemCost+" each.");
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public double getTotalCost() {
        double cost = quantity*itemCost;
        return cost;
    }
    
    public double getTotalWithTax() {
        double cost = quantity*itemCost;
        double total = cost+cost*0.12;
        return total;
    }
    
    public double quantityToCostCalculator(int quantity) {
        this.quantity = quantity;
        double cost = quantity*itemCost;
        return cost;
    }
    
    public double getItemCost() {
        return itemCost;
    }
    
    public boolean compareItemCost(ShoppingCartItem a) {
        if (a.getItemCost() > itemCost) {
            return true;
        }
        else {
            return false;
        }
    }
    
    public ShoppingCartItem copyCart() {
        return this;
    }
}
