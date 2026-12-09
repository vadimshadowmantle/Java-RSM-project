public abstract class Request {
    public static final String NEW = "NEW";
    public static final String IN_PROGRESS = "IN_PROGRESS";
    public static final String DONE = "DONE";

    private final int id;
    private final String title;
    private final Customer customer;
    private String status = NEW;

    public Request(int id, String title, Customer customer) {
        if (id <= 0 || title == null || title.isBlank()
                || customer == null) {
            throw new IllegalArgumentException("Invalid request");
        }
        this.id = id;
        this.title = title.strip();
        this.customer = customer;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public Customer getCustomer() { return customer; }
    public String getStatus() { return status; }

    public boolean changeStatus(String next) {
        if ((NEW.equals(status) && IN_PROGRESS.equals(next))
                || (IN_PROGRESS.equals(status) && DONE.equals(next))) {
            status = next;
            return true;
        }
        return false;
    }

    public String describe() {
        return describe(false);
    }

    public String describe(boolean includePhone) {
        String result = id + " | " + title + " | "
                + customer.getName() + " | " + status;
        if (includePhone) {
            String shown = customer.getPhone();
            if (shown.isEmpty()) {
                shown = "not set";
            }
            result += " | Phone: " + shown;
        }
        return result;
    }
}
