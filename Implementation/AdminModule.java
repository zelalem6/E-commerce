import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

    class AdminModule extends DeliveryModule { 
        static void adminMenu() {

        while (true) {
            System.out.println("\n========== ADMINISTRATOR MENU ==========");
            System.out.println("1. Manage Users");
            System.out.println("2. Manage Roles");
            System.out.println("3. Vendor Applications");
            System.out.println("4. Categories");
            System.out.println("5. Products");
            System.out.println("6. Marketplace");
            System.out.println("7. Orders");
            System.out.println("8. Payments");
            System.out.println("9. Refunds");
            System.out.println("10. Vendor Cashouts");
            System.out.println("11. Reviews");
            System.out.println("12. Delivery Management");
            System.out.println("13. Manage Delivery Personnel");
            System.out.println("14. Reports");
            System.out.println("15. Notifications");
            System.out.println("16. Profile");
            System.out.println("17. Logout");

            int choice = number("Choose: ");

            switch (choice) {
                case 1: manageUsers(); break;
                case 2: manageRoles(); break;
                case 3: vendorApplications(); break;
                case 4: manageCategories(); break;
                case 5: manageAllProducts(); break;
                case 6: AdminOperations.marketplace(); break;
                case 7: AdminOperations.manageOrders(); break;
                case 8: AdminOperations.viewPayments(); break;
                case 9: AdminOperations.refunds(); break;
                case 10: AdminOperations.manageCashouts(); break;
                case 11: AdminOperations.allReviews(); break;
                case 12: adminDeliveryMenu(); break;
                case 13: personnelManagementMenu(); break;
                case 14: AdminOperations.adminReports(); break;
                case 15: AdminOperations.showNotifications(); break;
                case 16: AdminOperations.profile(); break;
                case 17: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    static void adminDeliveryMenu() {
        while (true) {
            System.out.println("\n========== DELIVERY MANAGEMENT ==========");
            System.out.println("1. All Deliveries");
            System.out.println("2. Pending Deliveries");
            System.out.println("3. Assign Delivery Personnel");
            System.out.println("4. Reassign Delivery Personnel");
            System.out.println("5. Monitor Delivery Progress");
            System.out.println("6. Failed Deliveries");
            System.out.println("7. Completed Deliveries");
            System.out.println("8. Delivery Reports");
            System.out.println("9. Back");

            int choice = number("Choose: ");
            switch (choice) {
                case 1: allDeliveries(); break;
                case 2: pendingDeliveries(); break;
                case 3: assignDelivery(); break;
                case 4: reassignDelivery(); break;
                case 5: allDeliveries(); break;
                case 6: failedDeliveries(); break;
                case 7: completedDeliveries(); break;
                case 8: deliveryReports(); break;
                case 9: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

      static void personnelManagementMenu() {
        while (true) {
            System.out.println("\n========== DELIVERY PERSONNEL MANAGEMENT ==========");
            System.out.println("1. View Delivery Personnel");
            System.out.println("2. Create Delivery Personnel Account");
            System.out.println("3. Back");

            int choice = number("Choose: ");
            if (choice == 1) viewPersonnel();
            else if (choice == 2) createPersonnel();
            else if (choice == 3) return;
            else System.out.println("Invalid choice.");
        }
    }

    static void manageUsers() {
        System.out.println("\n========== USERS ==========");

        for (User u : users)
            System.out.println(u.id + " | " + u.name + " | " +
                    u.email + " | " + u.role + " | " + u.status);

        String email = read("Enter email to change account status (blank to back): ");
        if (email.isEmpty()) return;

        User u = findUser(email);

        if (u == null || u.role == Role.ADMINISTRATOR) {
            System.out.println("User not found or cannot be modified.");
            return;
        }

        System.out.println("1. Activate");
        System.out.println("2. Reject");
        System.out.println("3. Back");

        int choice = number("Choose: ");

        if (choice == 1) u.status = AccountStatus.ACTIVE;
        else if (choice == 2) u.status = AccountStatus.REJECTED;
        else return;

        notifyUser(email, "Your account status is now " + u.status + ".");
        System.out.println("Account status updated.");
    }

    static void manageRoles() {
        String email = read("User email: ");
        User u = findUser(email);

        if (u == null || u.role == Role.ADMINISTRATOR) {
            System.out.println("User not found or cannot be modified.");
            return;
        }

        System.out.println("1. Customer");
        System.out.println("2. Vendor");
        System.out.println("3. Delivery Personnel");

        int choice = number("New role: ");

        switch (choice) {
            case 1: u.role = Role.CUSTOMER; break;
            case 2: u.role = Role.VENDOR; break;
            case 3: u.role = Role.DELIVERY_PERSONNEL; break;
            default:
                System.out.println("Invalid role.");
                return;
        }

        System.out.println("Role updated.");
    }


    static void vendorApplications() {
        while (true) {
            System.out.println("\n========== VENDOR APPLICATIONS ==========");
            System.out.println("1. View All Applications");
            System.out.println("2. Approve Application");
            System.out.println("3. Reject Application");
            System.out.println("4. Back");

            int choice = number("Choose: ");
            if (choice == 1) {
                viewVendorApplications();
            } else if (choice == 2) {
                processVendorApplication(true);
            } else if (choice == 3) {
                processVendorApplication(false);
            } else if (choice == 4) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    static void viewVendorApplications() {
        boolean found = false;
        System.out.println("\n========== VENDOR APPLICATION LIST ==========");
        for (User u : users) {
            if (u.role == Role.VENDOR) {
                printVendorApplication(u);
                found = true;
            }
        }
        if (!found) System.out.println("No vendor applications found.");
    }


    static void printVendorApplication(User u) {
        System.out.println("\n----------------------------------------");
        System.out.println("Application ID: " + u.applicationId);
        System.out.println("Owner Full Name: " + u.name);
        System.out.println("Business Name: " + u.businessName);
        System.out.println("Email: " + u.email);
        System.out.println("Phone: " + u.phone);
        System.out.println("Business Address: " + u.businessAddress);
        System.out.println("Business Description: " + u.businessDescription);
        System.out.println("Status: " + u.status);
        System.out.println("----------------------------------------");
    }

    static void processVendorApplication(boolean approve) {
        String action = approve ? "APPROVE" : "REJECT";
        System.out.println("\n========== " + action + " VENDOR APPLICATION ==========");
        String id = read("Enter Application ID: ").toUpperCase();

        User vendor = null;
        for (User u : users) {
            if (u.role == Role.VENDOR &&
                    u.applicationId.equalsIgnoreCase(id)) {
                vendor = u;
                break;
            }
        }

        if (vendor == null) {
            System.out.println("Vendor application ID not found.");
            return;
        }

        printVendorApplication(vendor);

        if (vendor.status != AccountStatus.PENDING) {
            System.out.println("This application has already been processed.");
            return;
        }

        String confirmation = read((approve
                ? "Approve this application? (Y/N): "
                : "Reject this application? (Y/N): "));

        if (!confirmation.equalsIgnoreCase("Y")) {
            System.out.println("Action cancelled.");
            return;
        }

        vendor.status = approve ? AccountStatus.ACTIVE : AccountStatus.REJECTED;
        notifyUser(vendor.email, "Your vendor application " +
                (approve ? "has been approved." : "has been rejected."));
        System.out.println(approve
                ? "Vendor application approved successfully. Vendor can now log in."
                : "Vendor application rejected successfully.");
    }

    static void manageCategories() {
        while (true) {
            System.out.println("\n========== CATEGORY MANAGEMENT ==========");
            System.out.println("1. View Categories");
            System.out.println("2. Add Category");
            System.out.println("3. Remove Category");
            System.out.println("4. Back");

            int choice = number("Choose: ");

            if (choice == 1) {
                viewCategories();
            } else if (choice == 2) {
                String name = read("Category name: ");
                if (name.isEmpty()) continue;

                boolean exists = false;
                for (Category c : categories)
                    if (c.name.equalsIgnoreCase(name)) exists = true;

                if (exists) {
                    System.out.println("Category already exists.");
                } else {
                    categories.add(new Category(
                            categories.size() + 1, name));
                    System.out.println("Category added.");
                }
            } else if (choice == 3) {
                String name = read("Category name to remove: ");
                boolean removed = categories.removeIf(
                        c -> c.name.equalsIgnoreCase(name));

                System.out.println(removed ? "Category removed." :
                        "Category not found.");
            } else if (choice == 4) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }


}