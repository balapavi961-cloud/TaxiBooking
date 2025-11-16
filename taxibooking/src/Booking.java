public class Booking {
    private int bookingId;
    private int dropTime;
    private int amount;
    private Customer customer;

    Booking(int bookingId, int dropTime,int charge,Customer customer){
        this.bookingId = bookingId;
        this.dropTime = dropTime;
        this.amount = charge;
        this.customer = customer;
    }
    public int getBookingId(){
        return bookingId;
    }
    public int getDropTime(){
        return dropTime;
    }
    public int getAmount(){
        return amount;
    }
    public Customer getCustomer(){
        return customer;
    }
    public int getCustomerId(){
        return this.customer.getCustomerId();
    }
    public int getPickUpPoint(){
        return this.customer.getPickUp();
    }
    public int getDropPoint(){
        return this.customer.getDrop();
    }
    public int getPickUpTime(){
        return this.customer.getPickTime();
    }

}
