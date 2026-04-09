import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;

public class StarProtectVehicleSystem {
    private static Scanner scanner = new Scanner(System.in);
//    private static ArrayList<String> underwriterIds = new ArrayList<>();
//    private static ArrayList<String> underwriterPasswords = new ArrayList<>();
//    private static ArrayList<String> underwriterNames = new ArrayList<>();
//    private static ArrayList<Date> underwriterDOBs = new ArrayList<>();
//    private static ArrayList<Date> underwriterJoiningDates = new ArrayList<>();
    private static ArrayList<Integer> underwriterIds = new ArrayList<>();
    private static ArrayList<String> underwriterNames = new ArrayList<>();
    private static ArrayList<LocalDate> underwriterDOBs = new ArrayList<>();
    private static ArrayList<LocalDate> underwriterJoiningDates = new ArrayList<>();
    private static ArrayList<String> underwriterPasswords = new ArrayList<>();


    public static void main(String[] args) {
        // Default admin credentials
        String adminUserId = "admin";
        String adminPassword = "admin123";

        // Default underwriters
//        underwriterIds.add("uw1");
//        underwriterPasswords.add("password1");
//        underwriterNames.add("Underwriter 1");
//        underwriterDOBs.add(new Date());
//        underwriterJoiningDates.add(new Date());

        System.out.println("Welcome to Star Protect Vehicle System!");

        while (true) {
            System.out.println("\nPlease select your role:");
            System.out.println("1. Admin login");
            System.out.println("2. Underwriter login");
            System.out.println("3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    adminLogin(adminUserId, adminPassword);
                    break;
                case 2:
                    underwriterLogin();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private static void adminLogin(String adminUserId, String adminPassword) {
        System.out.println("Enter admin user ID:");
        String userId = scanner.nextLine();

        System.out.println("Enter admin password:");
        String password = scanner.nextLine();

        if (userId.equals(adminUserId) && password.equals(adminPassword)) {
            adminMenu();
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    private static void underwriterLogin() {
        System.out.println("Enter underwriter user ID:");
        String userId = scanner.nextLine();

        System.out.println("Enter underwriter password:");
        String password = scanner.nextLine();

        int index = underwriterIds.indexOf(userId);
        if (index != -1 && underwriterPasswords.get(index).equals(password)) {
            underwriterMenu(userId);
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Underwriter Registration");
            System.out.println("2. Search Underwriter by ID");
            System.out.println("3. Update Underwriter Password");
            System.out.println("4. Delete Underwriter by ID");
            System.out.println("5. View All Underwriters");
            System.out.println("6. View All Vehicles specific to Underwriter ID");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    registerUnderwriter();
                    break;
                case 2:
                    searchUnderwriterById();
                    break;
                case 3:
                    updateUnderwriterPassword();
                    break;
                case 4:
                    deleteUnderwriterById();
                    break;
                case 5:
                    viewAllUnderwriters();
                    break;
//                case 6:
//                    viewVehiclesByUnderwriterId();
//                    break;
                case 6:
                    System.out.println("Exiting Admin Menu...");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }



    private static void registerUnderwriter() {
        System.out.println("Enter underwriter name:");
        String name = scanner.nextLine();

        LocalDate dob = null;
        while (dob == null) {
            System.out.println("Enter underwriter DOB (YYYY-MM-DD):");
            dob = parseDate(scanner.nextLine());
        }

        LocalDate joiningDate = null;
        while (joiningDate == null) {
            System.out.println("Enter underwriter Joining Date (YYYY-MM-DD):");
            joiningDate = parseDate(scanner.nextLine());
        }

        String defaultPassword = null;
        while (defaultPassword == null) {
            System.out.println("Enter default password (at least one special character required):");
            defaultPassword = scanner.nextLine();
            if (!defaultPassword.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) {
                System.out.println("Password must contain at least one special character.");
                defaultPassword = null;
            }
        }

        int underwriterId = generateUnderwriterId();

        underwriterIds.add(underwriterId);
        underwriterNames.add(name);
        underwriterDOBs.add(dob);
        underwriterJoiningDates.add(joiningDate);
        underwriterPasswords.add(defaultPassword);

        System.out.println("Underwriter registered successfully with ID: " + underwriterId);
    }

    private static int generateUnderwriterId() {
        // Generate a unique underwriter ID by incrementing the last generated ID by 1
        if (underwriterIds.isEmpty()) {
            return 1; // If no IDs exist yet, start from 1
        } else {
            return underwriterIds.get(underwriterIds.size() - 1) + 1; // Increment the last generated ID
        }
    }
    private static LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            return null;
        }
    }

    private static void searchUnderwriterById() {
        System.out.println("Enter underwriter ID:");
        int searchId = scanner.nextInt();

        int index = underwriterIds.indexOf(searchId);
        if (index != -1) {
            // Found the underwriter
            System.out.println("Underwriter Details:");
            System.out.println("Underwriter ID: " + underwriterIds.get(index));
            System.out.println("Name: " + underwriterNames.get(index));
            System.out.println("DOB: " + underwriterDOBs.get(index));
            System.out.println("Joining Date: " + underwriterJoiningDates.get(index));
        } else {
            // Underwriter not found
            System.out.println("Invalid Underwriter ID");
            while (true) {
                System.out.println("1. Re-Enter Underwriter ID");
                System.out.println("2. Go Back");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        searchUnderwriterById();
                        return;
                    case 2:
                        return;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            }
        }
    }

    private static void updateUnderwriterPassword() {
        System.out.println("Enter underwriter ID:");
        int searchId = scanner.nextInt();

        int index = underwriterIds.indexOf(searchId);
        if (index != -1) {
            // Found the underwriter
            System.out.println("Enter new password:");
            String newPassword = scanner.nextLine();
            underwriterPasswords.set(index, newPassword);
            System.out.println("Password updated successfully for underwriter with ID: " + searchId);
        } else {
            // Underwriter not found
            System.out.println("Invalid Underwriter ID");
            while (true) {
                System.out.println("1. Re-Enter Underwriter ID");
                System.out.println("2. Go Back");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        updateUnderwriterPassword();
                        return;
                    case 2:
                        return;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            }
        }
    }

    private static void deleteUnderwriterById() {
        System.out.println("Enter underwriter ID:");
        String searchId = scanner.nextLine();

        int index = underwriterIds.indexOf(searchId);
        if (index != -1) {
            // Found the underwriter
            System.out.println("Are you sure you want to delete this underwriter? (1. Yes, 2. No)");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    underwriterIds.remove(index);
                    underwriterPasswords.remove(index);
                    underwriterNames.remove(index);
                    underwriterDOBs.remove(index);
                    underwriterJoiningDates.remove(index);
                    System.out.println("Underwriter with ID: " + searchId + " deleted successfully.");
                    break;
                case 2:
                    System.out.println("Deletion canceled.");
                    break;
                default:
                    System.out.println("Invalid choice, deletion canceled.");
                    break;
            }
        } else {
            // Underwriter not found
            System.out.println("Invalid Underwriter ID");
            while (true) {
                System.out.println("1. Re-Enter Underwriter ID");
                System.out.println("2. Go Back");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        deleteUnderwriterById();
                        return;
                    case 2:
                        return;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            }
        }
    }



//     private static void viewVehiclesByUnderwriterId() {
//        System.out.println("Enter underwriter ID:");
//        String searchId = scanner.nextLine();
//
//        int index = underwriterIds.indexOf(searchId);
//        if (index != -1) {
//            // Found the underwriter
//            System.out.println("Vehicles registered with Underwriter ID: " + searchId);
//            for (int i = 0; i < vehiclePolicyNos.size(); i++) {
//                if (vehicleNos.get(i).equals(searchId)) {
//                    System.out.println("PolicyNo: " + vehiclePolicyNos.get(i));
//                    System.out.println("VehicleNo: " + vehicleNos.get(i));
//                    System.out.println("VehicleType: " + vehicleTypes.get(i));
//                    System.out.println("CustomerName: " + customerNames.get(i));
//                    System.out.println("EngineNo: " + engineNos.get(i));
//                    System.out.println("ChasisNo: " + chasisNos.get(i));
//                    System.out.println("PhoneNo: " + phoneNos.get(i));
//                    System.out.println("PremiumAmnt: " + premiumAmnts.get(i));
//                    System.out.println("Type: " + insuranceTypes.get(i));
//                    System.out.println("FromDate: " + fromDates.get(i));
//                    System.out.println("ToDate: " + toDates.get(i));
//                    System.out.println("------------------------------------------");
//                }
//            }
//        } else {
//            // Underwriter not found
//            System.out.println("Invalid Underwriter ID");
//            while (true) {
//                System.out.println("1. Re-Enter Underwriter ID");
//                System.out.println("2. Go Back");
//                int choice = scanner.nextInt();
//                scanner.nextLine(); // Consume newline
//
//                switch (choice) {
//                    case 1:
//                        viewVehiclesByUnderwriterId();
//                        return;
//                    case 2:
//                        return;
//                    default:
//                        System.out.println("Invalid choice, please try again.");
//                }
//            }
//        }
//    }

    private static void viewAllUnderwriters() {
    System.out.println("All Underwriters:");
    for (int i = 0; i < underwriterIds.size(); i++) {
        System.out.println("Underwriter ID: " + underwriterIds.get(i));
        System.out.println("Name: " + underwriterNames.get(i));
        System.out.println("DOB: " + underwriterDOBs.get(i));
        System.out.println("Joining Date: " + underwriterJoiningDates.get(i));
        System.out.println("------------------------------------------");
    }
}


    private static void underwriterMenu(String userId) {
        // Implement Underwriter Menu
    }
}
