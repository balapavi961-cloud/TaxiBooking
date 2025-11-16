public  class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer(1,'A','B',9);
        Customer c2 = new Customer(2,'B','D',9);
        Customer c3 = new Customer(3,'B','C',11);

        BookingSystem bookingsystem = new BookingSystem(4);

        bookingsystem.bookTaxi(c1);
        bookingsystem.bookTaxi(c2);
        bookingsystem.bookTaxi(c3);

        bookingsystem.displayTaxi();
    }
}