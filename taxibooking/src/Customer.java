public class Customer {
    private int customerId;
    private char pickUp;
    private char drop;
    private int pickTime;

    Customer(int customerId,char pickUp,char drop,int pickTime)
    {
        this.customerId = customerId;
        this.pickUp = pickUp;
        this.drop = drop;
        this.pickTime = pickTime;
    }
    public int getCustomerId(){
        return customerId;
    }
    public char getPickUp(){
        return pickUp;
    }
    public char getDrop(){
        return drop;
    }
    public int getPickTime(){
        return pickTime;
    }
}
