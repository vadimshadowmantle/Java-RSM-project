public class NetworkRequest extends Request {
    private final String ipAddress;
    private final String location;


    public NetworkRequest(int id, String title,
                           Customer customer, String ipAddress, String location) {

        super(id, title, customer);
        this.ipAddress = ipAddress;
        this.location = location;

    }

    @Override
    public String describe(boolean includePhone) {
        return super.describe(includePhone)
                + " | ipAddress: " + ipAddress
                + " | Location: " + location;
    }
}