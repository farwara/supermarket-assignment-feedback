import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Step 1: Create 3 product lists (each >= 4 products)
        List<Product> productsHalbertEijn = new ArrayList<>();
        productsHalbertEijn.add(new Product("Bread", 1.00, 10));
        productsHalbertEijn.add(new Product("Cheese", 3.00, 8));
        productsHalbertEijn.add(new Product("Fruit", 2.00, 12));
        productsHalbertEijn.add(new Product("Toilet paper", 2.50, 6));

        List<Product> productsDumbo = new ArrayList<>();
        productsDumbo.add(new Product("Bread", 0.90, 15));
        productsDumbo.add(new Product("Cheese", 2.75, 10));
        productsDumbo.add(new Product("Fruit", 2.20, 5));
        productsDumbo.add(new Product("Milk", 1.25, 20));

        List<Product> productsHot = new ArrayList<>();
        productsHot.add(new Product("Bread", 1.10, 7));
        productsHot.add(new Product("Cheese", 3.40, 5));
        productsHot.add(new Product("Fruit", 1.95, 9));
        productsHot.add(new Product("Rice", 2.10, 14));

        // Step 3: Create 3 supermarkets, put them in a Map with the name as key
        SuperMarket halbertEijn = new SuperMarket("Halbert Eijn", productsHalbertEijn);
        SuperMarket dumbo = new SuperMarket("Dumbo", productsDumbo);
        SuperMarket hot = new SuperMarket("Hot", productsHot);

        Map<String, SuperMarket> superMarkets = new HashMap<>();
        superMarkets.put("halbert eijn", halbertEijn);
        superMarkets.put("dumbo", dumbo);
        superMarkets.put("hot", hot);

        // Customer + scanner
        Scanner scanner = new Scanner(System.in);
        System.out.print("What is your name? ");
        String customerName = scanner.nextLine();
        Customer customer = new Customer(customerName);

        // Step 6: endless loop with switch
        boolean running = true;
        while (running) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - Buy a product");
            System.out.println("3 - Restock a product");
            System.out.println("4 - Exit");

            int choice = readInt(scanner);

            switch (choice) {
                case 1: {
                    SuperMarket chosen = pickSuperMarket(scanner, superMarkets, "Which supermarket do you want to go to?");
                    customer.goToSupermarket(chosen);
                    break;
                }
                case 2: {
                    if (customer.superMarket == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }

                    System.out.print("Which product do you want to buy from " + customer.superMarket.name + "? ");
                    String productName = scanner.nextLine();
                    System.out.print("How many do you want to buy? ");
                    int amount = readInt(scanner);

                    customer.buyItem(productName, amount);
                    break;
                }
                case 3: {
                    SuperMarket chosen = pickSuperMarket(scanner, superMarkets, "Which supermarket do you want to restock?");
                    if (chosen == null) {
                        System.out.println("Pick a valid supermarket first.");
                        break;
                    }

                    System.out.print("Which product do you want to restock in " + chosen.name + "? ");
                    String productName = scanner.nextLine();
                    System.out.print("How many do you want to add? ");
                    int amount = readInt(scanner);

                    chosen.restockItem(productName, amount);
                    break;
                }
                case 4: {
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                }
                default: {
                    System.out.println("That is not valid input. Please choose 1, 2, 3 or 4.");
                    break;
                }
            }
        }

        scanner.close();
    }

    // BONUS: helper method so we don't repeat supermarket-selection code
    private static SuperMarket pickSuperMarket(Scanner scanner, Map<String, SuperMarket> superMarkets, String question) {
        System.out.println(question);
        System.out.println("Pick one of the following:");
        System.out.println("- Halbert Eijn");
        System.out.println("- Dumbo");
        System.out.println("- Hot");

        String choice = scanner.nextLine().toLowerCase();

        // getOrDefault returns null if not found (explicit)
        return superMarkets.getOrDefault(choice, null);
    }

    // Small helper for safe int reading, keeps the input clean
    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }
}
