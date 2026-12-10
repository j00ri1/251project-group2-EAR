package lawfirm;



import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

//Each menu option calls one of the 4 core functions from its own class

public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== Law Firm Operations System ==========");
            System.out.println("1. Create new case");
            System.out.println("2. Book appointment");
            System.out.println("3. Make payment");
            System.out.println("4. Assign hearing schedule");
            System.out.println("5. Show all data");
            System.out.println("0. Exit");
            choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1: createCaseMenu(); break;
                    case 2: bookAppointmentMenu(); break;
                    case 3: makePaymentMenu(); break;
                    case 4: assignHearingMenu(); break;
                    case 5: DataStore.printAll(); break;
                    case 0: System.out.println("Thank you for using the system. Goodbye!"); break;
                    default: System.out.println("Invalid option, please choose from the menu.");
                }
            } catch (Exception e) {
                // any error thrown by a core function is shown instead of stopping the program
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    // 1. Create new case  ->  Case.createCase()
    private static void createCaseMenu() {
        System.out.println("\n--- Create New Case ---");
        int lawyerID = readInt("Lawyer ID: ");
        Lawyer lawyer = DataStore.findLawyerByID(lawyerID);
        if (lawyer == null) {
            System.out.println("Lawyer not found.");
            return;
        }
        String nationalID = readText("Client national ID: ");
        System.out.println("Case types: " + String.join(", ", Case.CASE_TYPES));
        String caseType = readText("Case type: ");
        String opponentName = readText("Opponent name: ");
        String opponentID = readText("Opponent ID: ");
        double fee = readDouble("Total fee: ");

        Case newCase = Case.createCase(nationalID, caseType, opponentName, opponentID, fee, lawyer);
        if (newCase != null) {
            System.out.println("Case created successfully:");
            System.out.println(newCase);
        } else {
            System.out.println("The case was not created.");
        }
    }

    // 2. Book appointment  ->  Appointment.bookAppointment()
    private static void bookAppointmentMenu() {
        System.out.println("\n--- Book Appointment ---");
        String nationalID = readText("Client national ID: ");
        Client client = DataStore.findClientByNationalID(nationalID);
        if (client == null) {
            System.out.println("Client not found.");
            return;
        }
        System.out.println("Case types: " + String.join(", ", Case.CASE_TYPES));
        String caseType = readText("Case type: ");
        LocalDate date = readDate("Date (yyyy-MM-dd): ");
        LocalTime time = readTime("Time (HH:mm): ");
        String details = readText("Appointment details: ");

        Appointment appointment = Appointment.bookAppointment(client, caseType, date, time, details);
        if (appointment != null) {
            System.out.println("Appointment booked successfully:");
            System.out.println(appointment);
        } else {
            System.out.println("No lawyer is available at this time. Please choose another date or time.");
        }
    }

    // 3. Make payment  ->  Payment.processPayment()
    private static void makePaymentMenu() {
        System.out.println("\n--- Make Payment ---");
        int caseID = readInt("Case ID: ");
        double balance = DataStore.getRemainingBalance(caseID);
        if (balance < 0) {
            System.out.println("Case not found.");
            return;
        }
        System.out.println("Current remaining balance: " + balance);
        double amount = readDouble("Amount: ");
        System.out.println("Payment methods: " + String.join(", ", Payment.PAYMENT_METHODS));
        String method = readText("Payment method: ");

        Payment payment = Payment.processPayment(caseID, amount, method);
        if (payment != null) {
            System.out.println("Payment completed. Receipt:");
            System.out.println(payment);
        } else {
            System.out.println("Payment failed. Please check the amount and payment method.");
        }
    }

    
    // 4. Assign hearing schedule  ->  Hearing.assignHearing()
    private static void assignHearingMenu() {
        System.out.println("\n--- Assign Hearing Schedule ---");
        int caseID = readInt("Case ID: ");
        LocalDate date = readDate("Hearing date (yyyy-MM-dd): ");
        LocalTime time = readTime("Hearing time (HH:mm): ");
        String court = readText("Court details: ");

        Hearing hearing = Hearing.assignHearing(caseID, date, time, court);
        if (hearing != null) {
            System.out.println("Hearing scheduled successfully:");
            System.out.println(hearing);
        } else {
            System.out.println("The hearing was not scheduled. Check the case ID and the date.");
        }
    }

    
    // Input helpers: keep asking until the user enters a valid value
    private static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    private static LocalDate readDate(String message) {
        while (true) {
            try {
                return LocalDate.parse(readText(message));
            } catch (DateTimeParseException e) {
                System.out.println("Wrong format. Example: 2027-01-15");
            }
        }
    }

    private static LocalTime readTime(String message) {
        while (true) {
            try {
                return LocalTime.parse(readText(message));
            } catch (DateTimeParseException e) {
                System.out.println("Wrong format. Example: 10:30");
            }
        }
    }
}

