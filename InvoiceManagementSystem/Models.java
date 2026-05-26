import java.util.*;

public class Customer{
    String id;
    String name;

    Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }  
}

class Item{
    String name;
    int quantity;
    double price;

    Item(String name, int quantity, double price){
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

class Invoice{
    String invoiceId;
    String customerId;
    
    List<Item> items;

    Invoice(String invoiceId, String customerId){
        this.customerId = customerId;
        this.invoiceId = invoiceId;
        this.items = new ArrayList<>();
    }
    
    double calculateTotal(){
        double total = 0;
        for(Item item : items){
            total += item.quantity * item.price;
        }
        return total;
    }
}