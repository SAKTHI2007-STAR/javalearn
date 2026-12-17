public class ShoppingCartSystem {

    static class Customer {
        static int totalProducts = 0;

        String customerName;
        int cartProducts;

        Customer(String customerName) {
            this.customerName = customerName;
            this.cartProducts = 0;
        }

        void addProducts(int count) {
            if (count > 0) {
                cartProducts += count;
                totalProducts += count;
            }
        }

        void display() {
            System.out.println("Customer: " + customerName);
            System.out.println("Cart Products: " + cartProducts);
            System.out.println();
        }

        static void displayTotalProducts() {
            System.out.println("Total Products in All Carts: " +
                    totalProducts);
        }
    }

    public static void main(String[] args) {

        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Charan");

        c1.addProducts(5);
        c2.addProducts(3);
        c3.addProducts(7);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotalProducts();
    }
}