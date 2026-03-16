public class Customer {
    String name;
    SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    public void goToSupermarket(SuperMarket superMarket) {
        this.superMarket = superMarket;

        if (superMarket == null) {
            System.out.println("You did not pick a valid supermarket.");
        } else {
            System.out.println(this.name + " is now shopping at " + superMarket.name + ".");
        }
    }

    public void buyItem(String productName, int amount) {
        if (this.superMarket == null) {
            System.out.println("Pick a supermarket first.");
            return;
        }

        if (productName == null || productName.isBlank()) {
            System.out.println("Please enter a product name.");
            return;
        }

        for (Product product : superMarket.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                superMarket.buyItem(product, amount);
                return; // stop after first match
            }
        }

        System.out.println(superMarket.name + " does not sell '" + productName + "'.");
    }
}
