import java.util.*;

public class Main {

    static HashMap<Integer, Integer> inventory = new HashMap<>();

    static HashMap<Integer, String> productNames = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> productPrices = new HashMap<>();

    static HashSet<String> categories = new HashSet<>();

    static LinkedHashSet<String> recentlyAdded = new LinkedHashSet<>();

    static Scanner sc = new Scanner(System.in);

    public static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (inventory.containsKey(id)) {
            System.out.println("Product ID Already Exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Available Quantity: ");
        int quantity = sc.nextInt();

        if (price < 0 || quantity < 0) {
            System.out.println("Invalid Price or Quantity!");
            return;
        }

        inventory.put(id, quantity);
        productNames.put(id, name);
        productCategories.put(id, category);
        productPrices.put(id, price);

        categories.add(category);
        recentlyAdded.add(name);

        System.out.println("Product Added Successfully!");
    }

    public static void displayProducts() {

        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n---------- PRODUCT INVENTORY ----------");
        System.out.println("ID\tProduct\tCategory\tPrice\tQuantity");

        for (int id : inventory.keySet()) {
            System.out.println(
                id + "\t" +
                productNames.get(id) + "\t" +
                productCategories.get(id) + "\t" +
                productPrices.get(id) + "\t" +
                inventory.get(id)
            );
        }

        System.out.println("Total Products: " + inventory.size());
    }

    public static void searchProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {
            System.out.println("Product Found!");
            System.out.println("Product Name: " + productNames.get(id));
            System.out.println("Category: " + productCategories.get(id));
            System.out.println("Price: " + productPrices.get(id));
            System.out.println("Quantity: " + inventory.get(id));
        } else {
            System.out.println("Product Not Found!");
        }
    }

    public static void updateQuantity() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            System.out.print("Enter New Quantity: ");
            int quantity = sc.nextInt();

            if (quantity < 0) {
                System.out.println("Quantity Cannot Be Negative!");
                return;
            }

            inventory.put(id, quantity);

            System.out.println("Quantity Updated Successfully!");
        } else {
            System.out.println("Product Not Found!");
        }
    }

    public static void sellProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            System.out.print("Enter Quantity Sold: ");
            int sold = sc.nextInt();

            int available = inventory.get(id);

            if (sold <= 0) {
                System.out.println("Enter a Valid Quantity!");
            } else if (sold > available) {
                System.out.println("Insufficient Stock!");
            } else {

                inventory.put(id, available - sold);

                System.out.println("Sale Completed Successfully!");
                System.out.println("Product ID: " + id);
                System.out.println("Remaining Quantity: " + inventory.get(id));
            }

        } else {
            System.out.println("Product Not Found!");
        }
    }

    public static void removeProduct() {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            String name = productNames.get(id);
            String category = productCategories.get(id);

            inventory.remove(id);
            productNames.remove(id);
            productCategories.remove(id);
            productPrices.remove(id);

            boolean categoryUsed = productCategories.containsValue(category);

            if (!categoryUsed) {
                categories.remove(category);
            }

            boolean nameUsed = productNames.containsValue(name);

            if (!nameUsed) {
                recentlyAdded.remove(name);
            }

            System.out.println("Product Removed Successfully!");

        } else {
            System.out.println("Product Not Found!");
        }
    }

    public static void addCategory() {

        System.out.print("Enter Product Category: ");
        String category = sc.nextLine();

        if (categories.add(category)) {
            System.out.println("Category Added Successfully!");
        } else {
            System.out.println("Category Already Exists!");
        }
    }

    public static void displayCategories() {

        if (categories.isEmpty()) {
            System.out.println("No Categories Available!");
            return;
        }

        System.out.println("\n--------- PRODUCT CATEGORIES ---------");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("Total Unique Categories: " + categories.size());
    }

    public static void sortedCategories() {

        if (categories.isEmpty()) {
            System.out.println("No Categories Available!");
            return;
        }

        TreeSet<String> sorted = new TreeSet<>(categories);

        System.out.println("\n--------- SORTED CATEGORIES ----------");
        System.out.println("Alphabetical Order: " + sorted);

        System.out.println("First Category: " + sorted.first());
        System.out.println("Last Category: " + sorted.last());

        System.out.println("Descending Order: " + sorted.descendingSet());
    }

    public static void displayRecentlyAdded() {

        if (recentlyAdded.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n--------- RECENTLY ADDED PRODUCTS ---------");

        for (String name : recentlyAdded) {
            System.out.println(name);
        }

        System.out.println("Total Products: " + recentlyAdded.size());
    }

    public static void inventoryReport() {

        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        displayProducts();

        int total = 0;
        int highest = -1;
        int highestId = -1;

        System.out.println("\nProducts with Quantity Below 5:");

        for (int id : inventory.keySet()) {

            int quantity = inventory.get(id);

            total += quantity;

            if (quantity < 5) {
                System.out.println(productNames.get(id) + " - " + quantity);
            }

            if (quantity > highest) {
                highest = quantity;
                highestId = id;
            }
        }

        System.out.println("\nTotal Product Units: " + total);

        System.out.println("Highest Available Quantity: " + highest);
        System.out.println("Product Name: " + productNames.get(highestId));

        System.out.println("Unique Categories: " + categories);
        System.out.println("Total Unique Categories: " + categories.size());
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("       PRODUCT INVENTORY SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateQuantity();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    addCategory();
                    break;

                case 8:
                    displayCategories();
                    break;

                case 9:
                    sortedCategories();
                    break;

                case 10:
                    displayRecentlyAdded();
                    break;

                case 11:
                    inventoryReport();
                    break;

                case 12:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}