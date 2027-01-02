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

}