import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class ShopCart {
    public static void main(String[] args) {
        Map<String, String> cart = new HashMap<>();
        HashSet<String> brands = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose an option: add, remove, get, size, list, brands, exit");
            System.out.print("Your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "add":
                    System.out.print("Customer name: ");
                    String name = scanner.nextLine();
                    System.out.print("Mobile brand: ");
                    String brand = scanner.nextLine();

                    boolean existed = cart.containsKey(name);
                    cart.put(name, brand);

                    brands = new HashSet<>(cart.values());
                    System.out.println(existed ? "Updated existing customer." : "Added.");
                    break;
                case "remove":
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                        break;
                    }
                    System.out.print("Enter customer name to remove: ");
                    String removeName = scanner.nextLine();
                    if (cart.remove(removeName) != null) {
                        brands = new HashSet<>(cart.values());
                        System.out.println("Removed.");
                    } else {
                        System.out.println("Customer not found.");
                    }
                    break;
                case "get":
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                        break;
                    }
                    System.out.print("Enter customer name to get: ");
                    String getName = scanner.nextLine();
                    if (!cart.containsKey(getName)) {
                        System.out.println("Customer not found.");
                    } else {
                        System.out.println("Customer Name: " + getName + ", Mobile Brand: " + cart.get(getName));
                    }
                    break;
                case "size":
                    System.out.println("Size: " + cart.size());
                    break;
                case "list":
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                    } else {
                        int i = 0;
                        for (Map.Entry<String, String> e : cart.entrySet()) {
                            System.out.println(
                                    i++ + ": Customer Name: " + e.getKey() + ", Mobile Brand: " + e.getValue());
                        }
                    }
                    break;
                case "brands":
                    if (brands.isEmpty()) {
                        System.out.println("No brands recorded.");
                    } else {
                        System.out.println("Unique mobile brands:");
                        for (String b : brands) {
                            System.out.println("- " + b);
                        }
                    }
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown option.");
                    break;
            }
        }
    }
}
