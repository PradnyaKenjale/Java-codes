import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;

public class Vehicle_System {
    private static Scanner scanner = new Scanner(System.in);
    
    private static ArrayList<Integer> underwriterIds = new ArrayList<>();
    private static ArrayList<String> underwriterNames = new ArrayList<>();
    private static ArrayList<LocalDate> underwriterDOBs = new ArrayList<>();
    private static ArrayList<LocalDate> underwriterJoiningDates = new ArrayList<>();
    private static ArrayList<String> underwriterPasswords = new ArrayList<>();
    private static ArrayList<String> vehiclePolicyNos = new ArrayList<>();
    private static ArrayList<String> vehicleNos = new ArrayList<>();
    private static ArrayList<String> vehicleTypes = new ArrayList<>();
    private static ArrayList<String> customerNames = new ArrayList<>();
    private static ArrayList<String> engineNos = new ArrayList<>();
    private static ArrayList<String> chasisNos = new ArrayList<>();
    private static ArrayList<String> insuranceTypes = new ArrayList<>();
    private static ArrayList<Double> premiumAmnts = new ArrayList<>();
    private static ArrayList<LocalDate> fromDates = new ArrayList<>();
    private static ArrayList<LocalDate> toDates = new ArrayList<>();
    private static ArrayList<String> phoneNos = new ArrayList<>();


    public static void main(String[] args) {
        // Default admin id and password
        String adminUserId = "admin";
        String adminPassword = "admin123";

        System.out.println("Welcome to Star Protect Vehicle System!");

        while (true) {
            System.out.println("\nPlease select your role:");
            System.out.println("1. Admin login");
            System.out.println("2. Underwriter login");
            System.out.println("3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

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

     private static int loggedInUnderwriterId;
     private static void underwriterLogin() 
     {
        System.out.println("Enter underwriter user ID:");
        int userId = scanner.nextInt(); scanner.nextLine();
        System.out.println("Enter underwriter password:");
        String password = scanner.nextLine();

       int index = underwriterIds.indexOf(userId);
       if (index != -1 && underwriterPasswords.get(index).equals(password)) {
       int loggedInUnderwriterId = userId;
       underwriterMenu(userId);
       } 
       else
       {
    	   System.out.println("Invalid credentials. Please try again.");
       }    
     }
        
    private static int getUserID() {
        return loggedInUnderwriterId;
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Underwriter Registration");
            System.out.println("2. Search Underwriter by ID");
            System.out.println("3. Update Underwriter Password");
            System.out.println("4. Delete Underwriter by ID");
            System.out.println("5. View All Underwriters");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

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

    private static int generateUnderwriterId() 
    {
        if (underwriterIds.isEmpty()) {
            return 1;
        } else {
            return underwriterIds.get(underwriterIds.size() - 1) + 1; // 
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
        int searchId = scanner.nextInt(); scanner.nextLine();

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

    private static void deleteUnderwriterById() 
    {
        System.out.println("Enter underwriter ID:");
        int searchId = scanner.nextInt(); scanner.nextLine();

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
        } 
        else 
        {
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


    private static void underwriterMenu(int userId) {
    System.out.println("Welcome, Underwriter " + userId + "!");
    while (true) {
        System.out.println("\nUnderwriter Menu:");
        System.out.println("1. Create a new Vehicle Insurance");
        System.out.println("2. Renewal of a Policy");
        System.out.println("3. Changing of a policy");
        System.out.println("4. View Policy");
        System.out.println("5. Exit");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                createNewVehicleInsurance();
                break;
            case 2:
                renewalOfPolicy();
                break;
            case 3:
                changingOfPolicy();
                break;
            case 4:
                viewPolicy();
                break;
            case 5:
                System.out.println("Exiting Underwriter Menu...");
                return;
            default:
                System.out.println("Invalid choice, please try again.");
        }
    }
}

private static void createNewVehicleInsurance() {

    System.out.println("Enter Policy Number:");
    int policyNo = scanner.nextInt();
    scanner.nextLine(); 

    System.out.println("Enter Vehicle Number:");
    String vehicleNo = scanner.nextLine();

    System.out.println("Enter Vehicle Type (2-wheeler/4-wheeler):");
    String vehicleType = scanner.nextLine();

    System.out.println("Enter Customer Name:");
    String customerName = scanner.nextLine();

    System.out.println("Enter Engine Number:");
    String engineNo = scanner.nextLine();

    System.out.println("Enter Chasis Number:");
    String chasisNo = scanner.nextLine();

    System.out.println("Enter Phone Number (10 digits):");
    String phoneNo = scanner.nextLine();

    System.out.println("Enter Insurance Type (Full Insurance/Third Party):");
    String insuranceType = scanner.nextLine();

    double premiumAmt = (vehicleType.equals("2-wheeler")) ? 2500.00 : 6500.00;

    System.out.println("Enter From Date (YYYY-MM-DD):");
    LocalDate fromDate = parseDate(scanner.nextLine());
    if (fromDate == null) {
        return; 
    }

    LocalDate toDate = fromDate.plusDays(365);

    int loggedInUnderwriterId = getUserID();
  
    vehiclePolicyNos.add(String.valueOf(policyNo));
    vehicleNos.add(vehicleNo);
    vehicleTypes.add(vehicleType);
    customerNames.add(customerName);
    engineNos.add(engineNo);
    chasisNos.add(chasisNo);
    phoneNos.add(phoneNo);
    insuranceTypes.add(insuranceType);
    premiumAmnts.add(premiumAmt);
    fromDates.add(fromDate);
    toDates.add(toDate);
    underwriterIds.add(loggedInUnderwriterId);

    System.out.println("Insurance created successfully.");
}

private static void renewalOfPolicy() 
{
    System.out.println("Enter Policy Number:");
    String policyNo = scanner.nextLine();

    int index = vehiclePolicyNos.indexOf(policyNo);
    if (index != -1) {
        // Policy found
        System.out.println("Policy Details:");
        System.out.println("Policy Number: " + vehiclePolicyNos.get(index));
        System.out.println("Vehicle Number: " + vehicleNos.get(index));
        System.out.println("Vehicle Type: " + vehicleTypes.get(index));
        System.out.println("Customer Name: " + customerNames.get(index));
        System.out.println("Engine Number: " + engineNos.get(index));
        System.out.println("Chasis Number: " + chasisNos.get(index));
        System.out.println("Phone Number: " + phoneNos.get(index));
        System.out.println("Insurance Type: " + insuranceTypes.get(index));
        System.out.println("Premium Amount: " + premiumAmnts.get(index));
        System.out.println("From Date: " + fromDates.get(index));
        System.out.println("To Date: " + toDates.get(index));

        System.out.println("Press 'R' to confirm renewal:");
        String input = scanner.nextLine();

        if (input.equalsIgnoreCase("R")) 
        {
            System.out.println("Enter updated premium amount:");
            double updatedPremiumAmt = scanner.nextDouble();
            scanner.nextLine(); 

            LocalDate fromDate;
            LocalDate toDate;
            LocalDate currentDate = LocalDate.now();

            // Check if the policy is expired
            if (currentDate.isAfter(toDates.get(index))) 
            {
                fromDate = currentDate;
                toDate = currentDate.plusDays(365);
            } else
            {
                fromDate = toDates.get(index).plusDays(1); 
                toDate = fromDate.plusDays(365);
            }

            // Auto capture UnderwriterId
            int loggedInUnderwriterId = getUserID(); // Assuming method to capture UnderwriterId
            underwriterIds.set(index, loggedInUnderwriterId);
            // Save insurance details
            vehiclePolicyNos.add(policyNo);
            vehicleNos.add(vehicleNos.get(index));
            vehicleTypes.add(vehicleTypes.get(index));
            customerNames.add(customerNames.get(index));
            engineNos.add(engineNos.get(index));
            chasisNos.add(chasisNos.get(index));
            phoneNos.add(phoneNos.get(index));
            insuranceTypes.add(insuranceTypes.get(index));
//            premiumAmnts.add(updatedPremiumAmt);
            premiumAmnts.set(index, updatedPremiumAmt);
//            fromDates.add(fromDate);
//            toDates.add(toDate);
            fromDates.set(index, fromDate);
            toDates.set(index, toDate);

            underwriterIds.add(loggedInUnderwriterId);

            System.out.println("Policy renewed successfully.");
        } 
        else
        {
            System.out.println("Renewal cancelled.");
        }
    } 
    else 
    {
        System.out.println("Invalid Policy Number.");
    }
}

private static void changingOfPolicy() {
    System.out.println("Enter Policy Number:");
    String policyNo = scanner.nextLine();

    int index = vehiclePolicyNos.indexOf(policyNo);
    if (index != -1) {
        // Policy found
        String currentInsuranceType = insuranceTypes.get(index);
        System.out.println("Current Insurance Type: " + currentInsuranceType);

        if (currentInsuranceType.equalsIgnoreCase("Third Party")) {
            System.out.println("There's no provision to update the policy type from Third party to Full Insurance.");
        } else if (currentInsuranceType.equalsIgnoreCase("Full Insurance")) {
            System.out.println("Press 'U' to update the insurance type from Full Insurance to Third Party:");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("U")) {
                // Update insurance type to Third Party
                insuranceTypes.set(index, "Third Party");
                System.out.println("Insurance type updated successfully.");
            } else {
                System.out.println("Invalid choice.");
            }
        } else {
            System.out.println("Invalid Insurance Type.");
        }
    } else {
        System.out.println("Invalid Policy Number.");
    }
}

private static void viewPolicy() 
{
    System.out.println("Enter Policy Number:");
    String policyNo = scanner.nextLine();

    int index = vehiclePolicyNos.indexOf(policyNo);
    if (index != -1) {
        // Policy found
        System.out.println("Policy Details:");
        System.out.println("Policy Number: " + vehiclePolicyNos.get(index));
        System.out.println("Vehicle Number: " + vehicleNos.get(index));
        System.out.println("Vehicle Type: " + vehicleTypes.get(index));
        System.out.println("Customer Name: " + customerNames.get(index));
        System.out.println("Engine Number: " + engineNos.get(index));
        System.out.println("Chasis Number: " + chasisNos.get(index));
        System.out.println("Phone Number: " + phoneNos.get(index));
        System.out.println("Insurance Type: " + insuranceTypes.get(index));
        System.out.println("Premium Amount: " + premiumAmnts.get(index));
        System.out.println("From Date: " + fromDates.get(index));
        System.out.println("To Date: " + toDates.get(index));
     } 
    else 
    {
        System.out.println("No such policy exists, please try again.");
    }
}
}
