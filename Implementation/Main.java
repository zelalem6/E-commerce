import java.util.*;
import java.util.Locale.Category;

import javax.management.Notification;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main { 
    
    static Scanner sc = new Scanner(System.in);

    
    enum Role {
        CUSTOMER, VENDOR, DELIVERY_PERSONNEL, ADMINISTRATOR
    }

    enum AccountStatus {
        ACTIVE, PENDING, REJECTED
    }

    enum OrderStatus {
        PLACED, CONFIRMED, PROCESSING, READY_FOR_DELIVERY,
        OUT_FOR_DELIVERY, DELIVERED, CANCELLED
    }

    enum DeliveryStatus {
        PENDING, ASSIGNED, ACCEPTED, PICKED_UP,
        IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, FAILED
    }

    enum PaymentStatus {
        PAID, PENDING, REFUNDED
    }

     static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<Category> categories = new ArrayList<>();
    static ArrayList<CartItem> cart = new ArrayList<>();
    static ArrayList<Order> orders = new ArrayList<>();
    static ArrayList<Payment> payments = new ArrayList<>();
    static ArrayList<Delivery> deliveries = new ArrayList<>();
    static ArrayList<Review> reviews = new ArrayList<>();
    static ArrayList<Notification> notifications = new ArrayList<>();
    static ArrayList<Cashout> cashouts = new ArrayList<>();
    static ArrayList<Address> addresses = new ArrayList<>();

    
    static User currentUser = null;

    static int userId = 1;
    static int productId = 1;
    static int orderId = 1;
    static int paymentId = 1;
    static int deliveryId = 1;
    static int reviewId = 1;
    static int cashoutId = 1;
    static int addressId = 1;
    static int vendorApplicationId = 1;

static class User {
        int id;
        String name, email, password, phone;
        String businessName = "", businessAddress = "", businessDescription = "";
        String applicationId = "";
        Role role;
        AccountStatus status;
        BigDecimal wallet = BigDecimal.ZERO;

        
        User(String name, String email, String password,
             String phone, Role role, AccountStatus status) {
            this.id = userId++;
            this.name = name;
            this.email = email;
            this.password = password;
            this.phone = phone;
            this.role = role;
            this.status = status;
        }
    }

    static class Category {
        int id;
        String name;

        Category(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }
    static class Product {
        int id;
        String name, description, category, vendorEmail;
        BigDecimal price;
        int stock;
        boolean active = true;

       
        Product(String name, String description, String category,
                BigDecimal price, int stock, String vendorEmail) {
            this.id = productId++;
            this.name = name;
            this.description = description;
            this.category = category;
            this.price = price;
            this.stock = stock;
            this.vendorEmail = vendorEmail;
        }
    }

    static class CartItem {
        Product product;
        int quantity;

        // Initialize a cart item with its product and quantity.
        CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }
    }

     static class OrderItem {
        int productId;
        String productName, vendorEmail;
        int quantity;
        BigDecimal price;
        boolean ready = false;

        OrderItem(Product p, int quantity) {
            productId = p.id;
            productName = p.name;
            vendorEmail = p.vendorEmail;
            this.quantity = quantity;
            price = p.price;
        }

        BigDecimal subtotal() {
            return price.multiply(BigDecimal.valueOf(quantity));
        }
    }

    static class Order {
        int id;
        String customerEmail;
        ArrayList<OrderItem> items = new ArrayList<>();
        BigDecimal total;
        OrderStatus status;
        String address;
        LocalDateTime date;
 
        Order(String customerEmail, BigDecimal total, String address) {
            this.id = orderId++;
            this.customerEmail = customerEmail;
            this.total = total;
            this.address = address;
            this.status = OrderStatus.PLACED;
            this.date = LocalDateTime.now();
        }
    }

}