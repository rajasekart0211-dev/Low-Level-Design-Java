import java.util.*;

class Customer{
    private int customerId;
    private char pickUp;
    private char drop;
    private int pickTime;

    Customer(int id,char pickUp, char drop, int pickTime){
        this.customerId = id;
        this.pickUp = pickUp;
        this.drop = drop;
        this.pickTime = pickTime;
    }

    public int getCustomerId(){return customerId;}
    public char getPickUp(){return pickUp;}
    public char getDrop(){return drop;}
    public int getPickTime(){return pickTime;}
}

class Booking{
    private int bookingId;
    private int dropTime;
    private int amount;
    private Customer customer;

    Booking(int bookingId, int dropTime, int amount, Customer customer){
        this.bookingId = bookingId;
        this.dropTime = dropTime;
        this.amount = amount;
        this.customer = customer;
    }

    public int getBookingId(){return bookingId;}
    public int GetDropTime(){return dropTime;}
    public int getAmount(){return amount;}
    public Customer getCustomer(){return customer;}
}

class Taxi{
    private int taxiId;
    private char currentStop;
    private int freeTime;
    private int earnings;
    private List<Booking> bookings; 

    Taxi(int taxiID){
        this.taxiId = taxiID;
        this.currentStop = 'A';
        this.freeTime = 0;
        this.earnings =0;
        bookings = new ArrayList<>();
    }    

    public boolean isFree(char pickUp, int pickUpTime){
        int travelTime = Math.abs(currentStop - pickUp);

        if(freeTime + travelTime <= pickUpTime){
            return true;
        }
        return false;
    }

    public void assignBooking(Booking b){
        bookings.add(b);
    }

    public int getTaxiId(){return taxiId;}
    public char getCurrentStop(){return currentStop;}
    public int getFreeTime(){return freeTime;}
    public int getEarnigs(){return earnings;}
    public List getBookings(){return bookings;}  

    public void setFreeTime(int freeTime){ this.freeTime = freeTime; }
    public void setEarnings(int earnings){ this.earnings += earnings; }
    public void setCurrentStop(char stop){ this.currentStop = stop; }
} 

class BookingSystem{
    private List<Taxi> taxis;

    BookingSystem(int count){
        taxis = new ArrayList<>();

        for(int i = 0; i < count; i++){
            taxis.add(new Taxi(i));
        }
    }

    private int calculateCharges(char pickup, char drop){
        int distance = Math.abs(pickup - drop) * 15;
        int charges = 100;
        distance -= 5;
        charges += distance*10; 
        return charges;
    }

    Taxi findTaxi(char pickUp, int time){
        List<Taxi> freeTaxis= new ArrayList<>();

        for(Taxi taxi: taxis){
            if(taxi.isFree(pickUp, time)){
                freeTaxis.add(taxi); 
            }
        }

        if(freeTaxis.isEmpty()) return null;

        int minDistance = Integer.MAX_VALUE;
        for(Taxi taxi: freeTaxis){
            int distance = Math.abs(pickUp - taxi.getCurrentStop());

            if(distance < minDistance) minDistance = distance;
        }

        List<Taxi> closeTaxis = new ArrayList<>();

        for(Taxi taxi: freeTaxis){
            if(Math.abs(pickUp - taxi.getCurrentStop()) == minDistance){
                closeTaxis.add(taxi);
            }
        }

        Taxi selected = closeTaxis.get(0);

        for(Taxi taxi:closeTaxis){
            if(taxi.getEarnigs() < selected.getEarnigs()){
                selected = taxi;
            }
        }
        
        return selected;
    }

    void bookTaxi(Customer customer){
        Taxi selected = findTaxi(customer.getPickUp(), customer.getPickTime());

        int bookingId = 1;

        if(selected == null){
            System.out.println("No taxi available right now! please try again later!");
            return;
        }

        int travelTime = Math.abs(customer.getPickUp() + customer.getDrop());
        int dropTime = customer.getPickTime() + travelTime;
        int charges = calculateCharges(customer.getPickUp(), customer.getDrop());

        Booking booking = new Booking(bookingId, dropTime, charges, customer);
        bookingId++;

        selected.assignBooking(booking);
        selected.setFreeTime(dropTime);
        selected.setEarnings(charges);
        selected.setCurrentStop(customer.getDrop());

        System.out.println("Taxi "+ selected.getTaxiId() +" is allocated!");
    }

    void displayTaxi(){
        for(Taxi taxi: taxis){
            System.out.println("Taxi: "+taxi.getTaxiId()+"\n Earnings: "+taxi.getEarnigs());
        }
    }
}

class TaxiBookingSystem{
    public static void main(String[] args) {
        Customer c1 = new Customer(1, 'A', 'D', 5);
        Customer c2 = new Customer(2, 'B', 'C', 10);
        Customer c3 = new Customer(3, 'A', 'C', 5);

        BookingSystem bookingSystem = new BookingSystem(3);

        bookingSystem.bookTaxi(c1);
        bookingSystem.bookTaxi(c2);
        bookingSystem.bookTaxi(c3);

        bookingSystem.displayTaxi();
    }
}