public class Customer {
    private final int id;
    private final String name;
    private String phone = "";

    public Customer(int id, String name) {
        this(id, name, "");
    }

    public Customer(int id, String name, String phone) {
        if (id <= 0 || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid customer");
        }
        this.id = id;
        this.name = name.strip();
        if (!validPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone");
        }
        this.phone = phone.strip();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public boolean setPhone(String phone) {
        if (!validPhone(phone)) {
            return false;
        }
        this.phone = phone.strip();
        return true;
    }

    private boolean validPhone(String phone) {
        if (phone == null) {
            return false;
        }
        String cleaned = phone.strip();
        if (!cleaned.isEmpty()) {
            if (cleaned.length() < 7 || cleaned.length() > 15) {
                return false;
            }

            for (int i = 0; i < cleaned.length(); i++) {
                char c = cleaned.charAt(i);
                if (c < '0' || c > '9') {
                    return false;
                }
            }
        }
        return true;
    }

    public String describe() {
        return describe(false);
    }

    public String describe(boolean includePhone) {
        String result = id + " | " + name;
        if (includePhone) {
            String shown = phone;
            if (shown.isEmpty()) {
                shown = "not set";
            }
            result += " | Phone: " + shown;
        }
        return result;
    }
}

