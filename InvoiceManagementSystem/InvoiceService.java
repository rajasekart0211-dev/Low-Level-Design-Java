import java.util.*;

class InvoiceService{
    private final Map<String, Customer> customers = new HashMap<>(); 
    private final Map<String, Invoice> invoices = new HashMap<>(); 
    
    public void addCustomer(String id, String name){
        customers.put(id, new Customer(id, name));
        System.out.println("Customer Added SuccessFully!");
    }

    public void addInvoice(String id, String customerId){
        if(!customers.containsKey(customerId)){
            System.out.println("Customer Not found!");
            return;
        }
        invoices.put(id, new Invoice(id,customerId));
        System.out.println("Invoice Added Successfully!");
    }

    public void addItemToInvoice(String invoiceId, String item, int quantity, double price){
        Invoice invoice = invoices.get(invoiceId);
        if(invoice == null){
            System.out.println("Invoice not found!");
            return;
        }
        invoice.items.add(new Item(item, quantity, price));
        System.out.println("Item added to invoice!");
    }

    public void listAllCustomers(){
        if(customers.isEmpty()){
            System.out.println("No customers Found!");
            return;
        }
        for(Customer customer : customers.values()){
            System.out.println("ID: "+customer.id+", Name: "+customer.name);
        }
    }

    public void listAllInvoices(){
        if(invoices.isEmpty()){
            System.out.println("No invoices Found!");
            return;
        }
        for(Invoice invoice : invoices.values()){
            System.out.println("Invoice Id: "+invoice.invoiceId+", Customer Id: "+invoice.customerId);
        }
    }

    public void listInvoicesOfCustomers(String customerId){
        Boolean found = false;
        for(Invoice invoice : invoices.values()){
            if(invoice.customerId == customerId){
                System.out.println("Invoice Id: "+invoice.invoiceId+", customer Id: "+invoice.customerId);
                found = true;
            }
        }
        if(!found){
            System.out.println("No invoices found for the customer Id!");
        }
    }

    public void displayInvoiceDetails(String invoiceId){
        Invoice invoice = invoices.get(invoiceId);

        if(invoice == null){
            System.out.println("Invoice not Found!");
        }
        System.out.println("\n-----Invoice Details-----");
        System.out.println("Invoice Id: "+invoice.invoiceId);
        System.out.println("customer Id: "+invoice.customerId);
        System.out.println("Items: ");
        for(Item item : invoice.items){
            System.out.println("Item Name: "+item.name);
            System.out.println("Quatity: " + item.quantity);
            System.out.println("Price: "+item.price);
            System.out.println("Price for item: " +item.price * item.quantity);
        }
        System.out.println(invoice.calculateTotal());
    }
}