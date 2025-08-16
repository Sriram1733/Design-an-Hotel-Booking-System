import java.util.UUID;

public class Booking {
    private final String id;
    private final Customer customer;
    private final Hotel hotel;
    private final Room room;

    public Booking(Customer customer, Hotel hotel, Room room) {
        this.id = UUID.randomUUID().toString().substring(0,6);
        this.customer = customer;
        this.hotel = hotel;
        this.room = room;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public Room getRoom() {
        return room;
    }
}
