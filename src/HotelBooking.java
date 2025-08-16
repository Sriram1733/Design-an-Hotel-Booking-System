import java.util.*;

public class HotelBooking {
    private static HotelBooking instance;
    private final Map<String, List<Hotel>> hotels;
    private final Map<String,Booking> bookings;

    private HotelBooking() {
        this.hotels = new HashMap<>();
        this.bookings = new HashMap<>();
    }

    public static HotelBooking getInstance() {
        if(instance == null) {
            instance = new HotelBooking();
        }
        return instance;
    }

    public void addHotels(Hotel hotel) {
        if(!hotels.containsKey(hotel.getLocation())) {
            hotels.put(hotel.getLocation(),new ArrayList<>());
        }
        hotels.get(hotel.getLocation()).add(hotel);
    }

    public void searchHotels(String city, RoomType type) {
        List<Hotel> cityHotels = hotels.get(city);
        if (cityHotels == null || cityHotels.isEmpty()) {
            System.out.println("No hotels found in " + city);
            return;
        }

        for (Hotel hotel : cityHotels) {
            List<Room> matchingRooms = new ArrayList<>();
            for (Room room : hotel.getRooms()) {
                if (room.getType() == type && room.getStatus() == RoomStatus.AVAILABLE) {
                    matchingRooms.add(room);
                }
            }
            if (!matchingRooms.isEmpty()) {
                System.out.println("Hotel: " + hotel.getName());
                matchingRooms.forEach(System.out::println);
            }
        }
    }

    public void bookRoomsInHotel(Customer customer,Hotel hotel,Room room) {
        Booking booking = new Booking(customer,hotel,room);
        bookings.put(booking.getId(), booking);
        customer.addBookings(booking);
        room.setStatus(RoomStatus.BOOKED);
        for(Notification notification : customer.getNotifications()) {
            notification.sendMessage(customer);
        }
    }
}
