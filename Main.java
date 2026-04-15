import java.util.Scanner;

// 1. Consumer Class to store data
class Consumer {
    private int id;
    private String name;
    private int unitsConsumed;

    public Consumer(int id, String name, int unitsConsumed) {
        this.id = id;
        this.name = name;
        this.unitsConsumed = unitsConsumed;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getUnitsConsumed() { return unitsConsumed; }
}

// 2. TariffCalculator Class to handle business logic
class TariffCalculator {
    public double generateBill(Consumer consumer) {
        int units = consumer.getUnitsConsumed();
        double billAmount = 0;

        // Slab-based logic (Cumulative calculation)
        if (units <= 100) {
            billAmount = units * 1.5;
        } else if (units <= 200) {
            billAmount = (100 * 1.5) + (units - 100) * 2.5;
        } else if (units <= 300) {
            billAmount = (100 * 1.5) + (100 * 2.5) + (units - 200) * 4.0;
        } else {
            billAmount = (100 * 1.5) + (100 * 2.5) + (100 * 4.0) + (units - 300) * 6.0;
        }
        return billAmount;
    }

    public void displayBill(Consumer consumer) {
        double totalBill = generateBill(consumer);
        System.out.println("\n===================================");
        System.out.println("      ELECTRICITY BILL RECEIPT     ");
        System.out.println("===================================");
        System.out.println("Consumer ID    : " + consumer.getId());
        System.out.println("Name           : " + consumer.getName());
        System.out.println("Units Consumed : " + consumer.getUnitsConsumed());
        System.out.println("-----------------------------------");
        System.out.println("Total Electricity Bill: ₹" + totalBill);
        System.out.println("===================================\n");
    }
}

// 3. Main Execution Class (Filename must match this class name)
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Electricity Billing System ---");
        
        // Input details
        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Consume newline character

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        // Object Creation
        Consumer user = new Consumer(id, name, units);
        TariffCalculator calculator = new TariffCalculator();

        // Interaction and Output
        calculator.displayBill(user);

        sc.close();
    }
}