public class RepairRequest extends Request {
    private final String device;
    private final String diagnostics;

    public RepairRequest(int id, String title,
                         Customer customer, String device, String diagnostics) {

        super(id, title, customer);
        this.device = device;
        this.diagnostics = diagnostics;

    }

        @Override
                public String describe(boolean includePhone) {
                    return super.describe(includePhone)
                            + " | Device: " + device
                            + " | Diagnostics: " + diagnostics;
        }

}
