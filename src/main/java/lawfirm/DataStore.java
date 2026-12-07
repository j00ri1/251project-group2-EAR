package lawfirm;

import java.time.LocalDate;
import java.time.LocalTime;


public class DataStore {

    public static final int MAX = 100;  

    public static Client[] clients = new Client[MAX];
    public static int clientCount = 0;

    public static Lawyer[] lawyers = new Lawyer[MAX];        
    public static int lawyerCount = 0;

    public static Secretary[] secretaries = new Secretary[MAX];
    public static int secretaryCount = 0;

    public static UserAccount[] accounts = new UserAccount[MAX];
    public static int accountCount = 0;

    public static Case[] cases = new Case[MAX];
    public static int caseCount = 0;

    public static Appointment[] appointments = new Appointment[MAX];
    public static int appointmentCount = 0;

    public static Payment[] payments = new Payment[MAX];
    public static int paymentCount = 0;

    public static Hearing[] hearings = new Hearing[MAX];
    public static int hearingCount = 0;

    public static Document[] documents = new Document[MAX];
    public static int documentCount = 0;

    // used when a function creates a new object
    private static int nextCaseID, nextAppointmentID, nextPaymentID, nextHearingID, nextDocumentID;

    static {
        reset();
    }

  
    // Reset and sample data
    // Empties all arrays and loads the sample data again 
    public static void reset() {
        clients = new Client[MAX];           clientCount = 0;
        lawyers = new Lawyer[MAX];           lawyerCount = 0;
        secretaries = new Secretary[MAX];    secretaryCount = 0;
        accounts = new UserAccount[MAX];     accountCount = 0;
        cases = new Case[MAX];               caseCount = 0;
        appointments = new Appointment[MAX]; appointmentCount = 0;
        payments = new Payment[MAX];         paymentCount = 0;
        hearings = new Hearing[MAX];         hearingCount = 0;
        documents = new Document[MAX];       documentCount = 0;
        loadSampleData();
    }

    private static void loadSampleData() {
        LocalDate today = LocalDate.now();

        //Clients 
        Client c1 = new Client(1, "Sara Alharbi",   "1023456789", "sara@mail.com",   "0551234567");
        Client c2 = new Client(2, "Nora Alqahtani", "1034567890", "nora@mail.com",   "0552345678");
        Client c3 = new Client(3, "Fahad Alotaibi", "1045678901", "fahad@mail.com",  "0553456789");
        Client c4 = new Client(4, "Reem Alghamdi",  "1056789012", "reem@mail.com",   "0554567890");
        Client c5 = new Client(5, "Khalid Alzahrani", "1067890123", "khalid@mail.com", "0555678901");
        addClient(c1); addClient(c2); addClient(c3); addClient(c4); addClient(c5);

        // Lawyers + Manager
        Lawyer l1 = new Lawyer(1, "Ahmed Almalki",  "1078901234", "ahmed@lawfirm.com", "0561111111");
        Lawyer l2 = new Lawyer(2, "Huda Alshehri",  "1089012345", "huda@lawfirm.com",  "0562222222");
        Lawyer l3 = new Lawyer(3, "Omar Aldossary", "1090123456", "omar@lawfirm.com",  "0563333333");
        Manager m1 = new Manager(1, 4, "Mona Alsubaie", "1101234567", "mona@lawfirm.com", "0564444444");
        addLawyer(l1); addLawyer(l2); addLawyer(l3); addLawyer(m1);

        //Secretary 
        Secretary s1 = new Secretary(1, "Lama Alanazi", "1112345678", "lama@lawfirm.com", "0565555555");
        addSecretary(s1);

        // Cases 
        Case k1 = new Case(1, "Family",      "Majed Alharbi",   "1123456789", Case.STATUS_OPEN,        today.minusDays(40), 10000, c1, l1);
        Case k2 = new Case(2, "Commercial",  "Alnoor Company",  "7001234567", Case.STATUS_IN_PROGRESS, today.minusDays(90), 25000, c2, l2);
        Case k3 = new Case(3, "Labor",       "Alfajr Factory",  "7002345678", Case.STATUS_IN_PROGRESS, today.minusDays(60), 8000,  c3, l1);
        Case k4 = new Case(4, "Real Estate", "Saad Alqahtani",  "1134567890", Case.STATUS_OPEN,        today.minusDays(15), 15000, c4, l3);
        Case k5 = new Case(5, "Criminal",    "Public Prosecution", "7003456789", Case.STATUS_CLOSED,   today.minusDays(200), 12000, c1, l2);
        addCase(k1); addCase(k2); addCase(k3); addCase(k4); addCase(k5);

        // Appointments 
        addAppointment(new Appointment(1, today.plusDays(3), LocalTime.of(10, 0), Appointment.STATUS_PENDING,
        "Family", "Custody case", c1, l1));
        addAppointment(new Appointment(2, today.plusDays(3), LocalTime.of(10, 0), Appointment.STATUS_PENDING,
        "Commercial", "Contract review", c2, l2));
        addAppointment(new Appointment(3, today.plusDays(3), LocalTime.of(10, 0), Appointment.STATUS_PENDING,
        "Real Estate", "Property dispute", c4, l3));
        addAppointment(new Appointment(4, today.plusDays(7), LocalTime.of(11, 0), Appointment.STATUS_CANCELLED,
        "Labor", "Cancelled by client", c3, l1));
        addAppointment(new Appointment(5, today.plusDays(3), LocalTime.of(10, 0), Appointment.STATUS_PENDING,
        "Labor", "Salary claim", c3, m1));
        
        // Payments
        addPayment(new Payment(1, 4000,  6000,  today.minusDays(35), "Bank Transfer", k1));
        addPayment(new Payment(2, 10000, 15000, today.minusDays(80), "Credit Card",   k2));
        addPayment(new Payment(3, 5000,  10000, today.minusDays(20), "Cash",          k2));
        addPayment(new Payment(4, 12000, 0,     today.minusDays(150), "Bank Transfer", k5));  // fully paid

        
        nextCaseID = caseCount + 1;
        nextAppointmentID = appointmentCount + 1;
        nextPaymentID = paymentCount + 1;
        nextHearingID = hearingCount + 1;
        nextDocumentID = documentCount + 1;
    }

   
    //add methods  
    public static boolean addClient(Client c)           { if (clientCount == MAX) return false; clients[clientCount++] = c; return true; }
    public static boolean addLawyer(Lawyer l)           { if (lawyerCount == MAX) return false; lawyers[lawyerCount++] = l; return true; }
    public static boolean addSecretary(Secretary s)     { if (secretaryCount == MAX) return false; secretaries[secretaryCount++] = s; return true; }
    public static boolean addAccount(UserAccount a)     { if (accountCount == MAX) return false; accounts[accountCount++] = a; return true; }
    public static boolean addCase(Case k)               { if (caseCount == MAX) return false; cases[caseCount++] = k; return true; }
    public static boolean addAppointment(Appointment a) { if (appointmentCount == MAX) return false; appointments[appointmentCount++] = a; return true; }
    public static boolean addPayment(Payment p)         { if (paymentCount == MAX) return false; payments[paymentCount++] = p; return true; }
    public static boolean addHearing(Hearing h)         { if (hearingCount == MAX) return false; hearings[hearingCount++] = h; return true; }
    public static boolean addDocument(Document d)       { if (documentCount == MAX) return false; documents[documentCount++] = d; return true; }

    
    //used when creating new objects 
    public static int nextCaseID()        { return nextCaseID++; }
    public static int nextAppointmentID() { return nextAppointmentID++; }
    public static int nextPaymentID()     { return nextPaymentID++; }
    public static int nextHearingID()     { return nextHearingID++; }
    public static int nextDocumentID()    { return nextDocumentID++; }

    
    // Find methods  
    public static Client findClientByNationalID(String nationalID) {
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getNationalID().equals(nationalID)) return clients[i];
        }
        return null;
    }

    public static Client findClientByID(int clientID) {
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getClientID() == clientID) return clients[i];
        }
        return null;
    }

    public static Lawyer findLawyerByID(int lawyerID) {
        for (int i = 0; i < lawyerCount; i++) {
            if (lawyers[i].getLawyerID() == lawyerID) return lawyers[i];
        }
        return null;
    }

    public static UserAccount findAccountByUsername(String username) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getUsername().equals(username)) return accounts[i];
        }
        return null;
    }

    public static Case findCaseByID(int caseID) {
        for (int i = 0; i < caseCount; i++) {
            if (cases[i].getCaseID() == caseID) return cases[i];
        }
        return null;
    }

    public static Appointment findAppointmentByID(int appointmentID) {
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getAppointmentID() == appointmentID) return appointments[i];
        }
        return null;
    }

    
    public static boolean isLawyerAvailable(Lawyer lawyer, LocalDate date, LocalTime time) {
        for (int i = 0; i < appointmentCount; i++) {
            Appointment a = appointments[i];
            if (a.getLawyer() == lawyer
                    && a.getAppointmentDate().equals(date)
                    && a.getAppointmentTime().equals(time)
                    && !a.getStatus().equals(Appointment.STATUS_CANCELLED)) {
                return false;
            }
        }
        return true;
    }

    //number of remaining balance
    public static double getRemainingBalance(int caseID) {
        Case k = findCaseByID(caseID);
        if (k == null) return -1;
        double paid = 0;
        for (int i = 0; i < paymentCount; i++) {
            if (payments[i].getCase().getCaseID() == caseID) paid += payments[i].getPaymentAmount();
        }
        return k.getTotalFee() - paid;
    }

    //number of hearings saved for a case 
    public static int countHearingsForCase(int caseID) {
        int n = 0;
        for (int i = 0; i < hearingCount; i++) {
            if (hearings[i].getCase().getCaseID() == caseID) n++;
        }
        return n;
    }

   
    public static void printAll() {
        System.out.println("===== CLIENTS (" + clientCount + ") =====");
        for (int i = 0; i < clientCount; i++) System.out.println(clients[i]);
        System.out.println("\n===== LAWYERS (" + lawyerCount + ") =====");
        for (int i = 0; i < lawyerCount; i++) System.out.println(lawyers[i]);
        System.out.println("\n===== SECRETARIES (" + secretaryCount + ") =====");
        for (int i = 0; i < secretaryCount; i++) System.out.println(secretaries[i]);
        System.out.println("\n===== USER ACCOUNTS (" + accountCount + ") =====");
        for (int i = 0; i < accountCount; i++) System.out.println(accounts[i]);
        System.out.println("\n===== CASES (" + caseCount + ") =====");
        for (int i = 0; i < caseCount; i++) System.out.println(cases[i]);
        System.out.println("\n===== APPOINTMENTS (" + appointmentCount + ") =====");
        for (int i = 0; i < appointmentCount; i++) System.out.println(appointments[i]);
        System.out.println("\n===== PAYMENTS (" + paymentCount + ") =====");
        for (int i = 0; i < paymentCount; i++) System.out.println(payments[i]);
        System.out.println("\n===== HEARINGS (" + hearingCount + ") =====");
        for (int i = 0; i < hearingCount; i++) System.out.println(hearings[i]);
        System.out.println("\n===== DOCUMENTS (" + documentCount + ") =====");
        for (int i = 0; i < documentCount; i++) System.out.println(documents[i]);
    }
}
