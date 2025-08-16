public class Room {
    private final int id;
    private final RoomType type;
    private final int price;
    private RoomStatus status;


    public Room(int id, RoomType type, int price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.status = RoomStatus.AVAILABLE;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public RoomType getType() {
        return type;
    }

    public int getPrice() {
        return price;
    }

    public RoomStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", type=" + type +
                ", price=" + price +
                ", status=" + status +
                '}';
    }
}
