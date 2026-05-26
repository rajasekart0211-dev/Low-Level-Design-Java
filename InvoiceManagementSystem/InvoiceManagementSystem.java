import java.util.*;

class InvoiceManagementSystem{
    static Scanner scanner = new Scanner(System.in);

    static InvoiceService service = new InvoiceService();
    public static void main(String[] args) {
        
        while(true){
            System.out.println("\n-----Invoice Management System");
            System.out.println("1. Add a customer");
            System.out.println("2. Add an Invoice");
            System.out.println("3. Add items to an Invoice");
            System.out.println("4. List all Customers");
            System.out.println("5. List All Invoices");
            System.out.println("6. List all invoices of Customer");
            System.out.println("7. Display full Details of invoice");
            System.out.println("8. Exit");
            System.out.print("\nChoose an Option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch(option){
                case 1 -> addCustomer();
                case 2 -> addInvoice();
                case 3 -> addItemsToInvoice();
                case 4 -> service.listAllCustomers();
                case 5 -> service.listAllInvoices();
                case 6 -> listInvoicesOfCustomers();
            }
        }

    }
}