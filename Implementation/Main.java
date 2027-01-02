import java.util.*;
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

}