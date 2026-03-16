import java.util.ArrayList;
import java.util.List;

public class SuperMarket {
    String name;
    List<Product> products;

    public SuperMarket(String name, List<Product> products) {
        this.name = name;

        // Prevent NullPointerExceptions: never store a null list
        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    public void buyItem(Product product, int amount) {
        if (product == null) {
            System.out.println("Product does not exist.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Please enter an amount bigger than 0.");
            return;
        }

        if (product.amount >= amount) {
            product.amount -= amount;
            double total = product.price * amount;
            System.out.println("You bought " + amount + " " + product.name + " for " + total + " euro.");
        } else {
            System.out.println(
                    "You cannot buy " + amount + " " + product.name + ", we have only " + product.amount + " " + product.name + " in stock."
            );
        }
    }

    public void restockItem(String productName, int amount) {
        if (productName == null || productName.isBlank()) {
            System.out.println("Please enter a product name.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Please enter an amount bigger than 0.");
            return;
        }

        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                System.out.println("Restocked " + amount + " " + product.name + ". New stock: " + product.amount);
                return;
            }
        }

        System.out.println(this.name + " does not have '" + productName + "' in the product list, so it cannot be restocked.");
    }
}
