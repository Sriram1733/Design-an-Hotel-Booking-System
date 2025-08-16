public class SMS implements Notification{
    @Override
    public void sendMessage(Customer customer) {
        System.out.println("Your Hotel is booked successfully are send via this number : " + customer.getPhoneNo());
    }
}
