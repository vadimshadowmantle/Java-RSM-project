public class Main {
    public static void main(String[] args) {
        Customer anna = new Customer(1, "Anna");
        Customer max = new Customer(2, "Max", "1234567890");


        System.out.println(anna.describe(true));
        System.out.println("Phone updated: "
                + anna.setPhone("9876543210"));
        System.out.println("Phone updated: " + anna.setPhone("abc"));



    }
}
