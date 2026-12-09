public class SoftwareRequest extends Request {
    private final String softwareName;
    private final String version;


    public SoftwareRequest(int id, String title,
                         Customer customer, String softwareName, String version) {

        super(id, title, customer);
        this.softwareName = softwareName;
        this.version = version;

    }

    @Override
    public String describe(boolean includePhone) {
        return super.describe(includePhone)
                + " | SoftwareName: " + softwareName
                + " | Version: " + version;
    }
}
