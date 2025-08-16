import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String name;
    private final String email;
    private final String phoneNo;
    private final List<Notification> notifications;
    private final List<Booking> bookings;

    public Customer(String name, String email, String phoneNo, List<Notification> notifications) {
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.notifications = notifications;
        this.bookings = new ArrayList<>();
    }

    public void addBookings(Booking booking) {
        bookings.add(booking);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}
