import java.util.*;

public class Taxi{
    int id;
    char currentPoint = 'A';
    int earnings = 0;

    List<Booking> bookings= new ArrayList<>();  

    Taxi(int id){
        this.id = id;
    }

    public boolean isAvailable(int pickUpTime){
        if(bookings.isEmpty()) return true;

        Booking lastBooking = bookings.get(bookings.size() - 1);
        return lastBooking.dropTime <= pickUpTime;
    }
    
}