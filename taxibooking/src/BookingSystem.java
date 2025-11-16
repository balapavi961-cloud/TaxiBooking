import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Taxi> taxis;
    int bookingid = 1;
    BookingSystem(int taxiCount){
        taxis = new ArrayList<>();
        for(int i=1;i<=taxiCount;i++){
            taxis.add(new Taxi(i));
        }
    }

    public int calculateCharges(char pickup,char drop){
        int distance = Math.abs(pickup - drop) * 15;
        int charge = 100;
        distance -= 5;
        charge += distance * 10;
        return charge;
    }
    Taxi findTaxi(char pickup,int pickUpTime){
        List<Taxi> freetaxi = new ArrayList<>();
        for(Taxi t : taxis){
            if(t.isFree(pickup,pickUpTime)){
                freetaxi.add(t);
            }
        }
        if(freetaxi.isEmpty()){
            return null;
        }
        int minDistance = Integer.MAX_VALUE;
        for(Taxi t : freetaxi){
            int distance = Math.abs(pickup - t.getCurrentSpot());
            if(distance < minDistance){
                minDistance = distance;
            }
        }
        List<Taxi> closed = new ArrayList<>();
        for(Taxi t : freetaxi){
            int distance = Math.abs(pickup - t.getCurrentSpot());
            if(distance == minDistance){
                closed.add(t);
            }
        }
        Taxi selected = closed.get(0);
        for(Taxi t : closed){
            if(t.getEarnings() < selected.getEarnings()){
                selected = t;
            }
        }
        return selected;
    }
    public void bookTaxi(Customer c){
        Taxi selected = findTaxi(c.getPickUp(),c.getPickTime());

        if(selected == null){
            System.out.println("No taxi is Available");
        }
        int travelTime = Math.abs(c.getPickUp() - c.getDrop());
        int dropTime = c.getPickTime() + travelTime;
        int charges = calculateCharges(c.getPickUp(),c.getDrop());
        Booking booking = new Booking(bookingid, dropTime,charges,c);
        bookingid++;

        assert selected != null;
        selected.assignBooking(booking);

        selected.setFreeTime(dropTime);
        selected.setEarnings(selected.getEarnings()+charges);
        selected.setCurrentSpot(c.getDrop());

        System.out.println("Taxi -"+selected.getTaxiId()+" is allocated");
    }
    void displayTaxi(){
        for(Taxi t : taxis){
            System.out.println("Taxi-"+t.getTaxiId()+" Earnigs : "+t.getEarnings());
            System.out.println("Booking Id\tCustomer Id\tFrom\tTo\tPickup Time\tDrop Time\tCharges");
            for(Booking b : t.getBookings()){
                System.out.println(b.getBookingId()+"\t\t"+b.getCustomer().getCustomerId()+"\t\t"+b.getPickUpPoint()+"\t\t"+b.getDropPoint()+"\t\t"+b.getPickUpTime()+"\t\t"+b.getDropTime()+"\t\t"+b.getAmount());
            }
            System.out.println();
        }
    }
}
