import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Design a Hotel Management System");

        HotelBooking booking = HotelBooking.getInstance();

        // customer
        Customer sriram = new Customer("Sriram", "sri@gmail.com", "7305735578", Arrays.asList(new Email(),new SMS()));

        // Create Add Rooms
        Room room1 = new Room(1,RoomType.SINGLE,500);
        Room room2 = new Room(2,RoomType.DOUBLE,1000);

        // Create Hotels
        Hotel hotel = new Hotel("101","Oyo","Chennai");
        hotel.addRooms(room1);
        hotel.addRooms(room2);

        // add Hotels
        booking.addHotels(hotel);

        // search hotels
        booking.searchHotels("Chennai",RoomType.SINGLE);

        // Book Rooms
        booking.bookRoomsInHotel(sriram, hotel, room1);
    }
}