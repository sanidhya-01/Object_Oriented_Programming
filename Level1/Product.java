import java.util.ArrayList;
import java.util.List;

// Product Class
class Product {
    private String productName;
    private double price;

    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}

// Order Class (Aggregation with Products)
class Order {
    private int orderId;
    private Customer customer;
    private List<Product> products;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void showOrderDetails() {
        System.out.println("Order ID: " + orderId + " placed by " + customer.getName());
        System.out.println("Products in this order:");
        for (Product p : products) {
            System.out.println("- " + p.getProductName() + " ($" + p.getPrice() + ")");
        }
        System.out.println("Total Price: $" + calculateTotal());
    }
}

// Customer Class
class Customer {
    private String name;
    private List<Order> orders;

    public Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Customer places an order (Communication)
    public Order placeOrder(int orderId) {
        Order newOrder = new Order(orderId, this);
        orders.add(newOrder);
        System.out.println(name + " placed Order ID: " + orderId);
        return newOrder;
    }

    // Show all orders by customer
    public void showOrders() {
        System.out.println("Orders placed by " + name + ":");
        for (Order o : orders) {
            o.showOrderDetails();
            System.out.println();
        }
    }
}

// Main Class for Demo
public class ECommerceDemo {
    public static void main(String[] args) {
        // Create Products
        Product p1 = new Product("Laptop", 750.00);
        Product p2 = new Product("Headphones", 50.00);
        Product p3 = new Product("Mouse", 25.00);

        // Create Customers
        Custom
