import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class AdminOperations extends AdminModule {

        static void marketplace() {
        displayProducts();
        System.out.println("\nRegistered vendors:");
        for (User u : users)
            if (u.role == Role.VENDOR &&
                    u.status == AccountStatus.ACTIVE)
                System.out.println(u.name + " | " + u.email);
    } 


    static void manageOrders() {
        for (Order o : orders)
            System.out.println("Order #" + o.id +
                    " | Customer: " + o.customerEmail +
                    " | Total: " + o.total +
                    " | Status: " + o.status);

        int id = number("Order ID to manage (0 to back): ");
        if (id == 0) return;

        Order o = findOrder(id);

        if (o == null) {
            System.out.println("Order not found.");
            return;
        }

        System.out.println("1. Confirm Order");
        System.out.println("2. Cancel Order");
        System.out.println("3. Back");

        int choice = number("Choose: ");

        if (choice == 1) {
            o.status = OrderStatus.CONFIRMED;
            notifyUser(o.customerEmail, "Your order was confirmed.");
        } else if (choice == 2) {
            cancelOrder(o);
        } else {
            return;
        }

        System.out.println("Order updated.");
    }

    static void cancelOrder(Order o) {
        if (o.status == OrderStatus.DELIVERED ||
                o.status == OrderStatus.CANCELLED) {
            System.out.println("Order cannot be cancelled.");
            return;
        }

        for (OrderItem item : o.items) {
            Product p = findProduct(item.productId);
            if (p != null) p.stock += item.quantity;
        }

        o.status = OrderStatus.CANCELLED;

        Delivery d = findDeliveryByOrder(o.id);
        if (d != null && d.status != DeliveryStatus.DELIVERED)
            d.status = DeliveryStatus.FAILED;

        for (Payment p : payments) {
            if (p.orderId == o.id && p.status == PaymentStatus.PAID)
                p.status = PaymentStatus.REFUNDED;
        }

        notifyUser(o.customerEmail, "Your order was cancelled.");
    }


      static void viewPayments() {
        System.out.println("\n========== PAYMENTS ==========");

        for (Payment p : payments)
            System.out.println("Payment #" + p.id +
                    " | Order #" + p.orderId +
                    " | " + p.amount + " ETB | " +
                    p.method + " | " + p.status);
    }

    static void refunds() {
        int id = number("Order ID to refund: ");
        Order o = findOrder(id);

        if (o == null) {
            System.out.println("Order not found.");
            return;
        }

        boolean refunded = false;

        for (Payment p : payments) {
            if (p.orderId == id && p.status == PaymentStatus.PAID) {
                p.status = PaymentStatus.REFUNDED;
                refunded = true;
            }
        }

        if (refunded) {
            notifyUser(o.customerEmail,
                    "Payment for order #" + id + " has been refunded.");
            System.out.println("Refund recorded.");
        } else {
            System.out.println("No refundable payment found.");
        }
    }


}