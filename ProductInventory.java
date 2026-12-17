public class ProductInventory {

    static class Product {
        static double taxPercentage = 18.0;

        int productId;
        String name;
        double price;

        static {
            System.out.println("Inventory Management System Loaded");
            System.out.println("Initial Tax: " + taxPercentage + "%");
            System.out.println();
        }

        Product(int productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            this.price = price;
        }

        void display() {
            System.out.println("Product ID: " + productId);
            System.out.println("Product Name: " + name);
            System.out.println("Product Price: Rs. " + price);
            System.out.println("Final Price: Rs. " +
                    calculateFinalPrice(price));
            System.out.println();
        }

        static void changeTax(double tax) {
            taxPercentage = tax;
        }

        static double calculateFinalPrice(double price) {
            return price + (price * taxPercentage / 100);
        }
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Keyboard", 1500);

        System.out.println("Before Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        Product.changeTax(12.0);

        System.out.println("After Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final price for Rs. 1000: Rs. " +
                Product.calculateFinalPrice(1000));
    }
}