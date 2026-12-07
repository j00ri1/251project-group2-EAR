package lawfirm;

import java.time.LocalDate;


public class Case {

    
    public static final String[] CASE_TYPES = {"Family", "Criminal", "Commercial", "Labor", "Real Estate"};
    public static final String STATUS_OPEN = "Open";
    public static final String STATUS_IN_PROGRESS = "In Progress";
    public static final String STATUS_CLOSED = "Closed";

    private int caseID;
    private String caseType;
    private String opponentName;
    private String opponentID;
    private String caseStatus;
    private LocalDate openingDate;
    private double totalFee;      

   
    private Client client;        
    private Lawyer lawyer;        

    public Case(int caseID, String caseType, String opponentName, String opponentID,
                String caseStatus, LocalDate openingDate, double totalFee,
                Client client, Lawyer lawyer) {
        this.caseID = caseID;
        this.caseType = caseType;
        this.opponentName = opponentName;
        this.opponentID = opponentID;
        this.caseStatus = caseStatus;
        this.openingDate = openingDate;
        this.totalFee = totalFee;
        this.client = client;
        this.lawyer = lawyer;
    }

    
    public static boolean isValidCaseType(String type) {
        if (type == null) return false;
        for (String t : CASE_TYPES) {
            if (t.equalsIgnoreCase(type)) return true;
        }
        return false;
    }

   
    public static Case createCase(String clientNationalID, String caseType, String opponentName,
                                  String opponentID, double totalFee, Lawyer lawyer) {
       
    //Check required fields
    if (clientNationalID == null || clientNationalID.isBlank()
            || caseType == null || caseType.isBlank()
            || opponentName == null || opponentName.isBlank()
            || opponentID == null || opponentID.isBlank()) {
        throw new IllegalArgumentException("Missing fields");
    }

    //Check client exists
    Client client = DataStore.findClientByNationalID(clientNationalID);

    if (client == null) {
        throw new IllegalArgumentException("Client not found");}
    
    //Check lawyer exists
    if (lawyer == null || DataStore.findLawyerByID(lawyer.getLawyerID()) == null) {
        throw new IllegalArgumentException("Lawyer not found");}

    //Check case type
    if (!isValidCaseType(caseType)) {
        throw new IllegalArgumentException("Invalid case type");}

    //Create new case
    int caseID = DataStore.nextCaseID();

    Case newCase = new Case(
            caseID,
            caseType,
            opponentName,
            opponentID,
            STATUS_OPEN,
            LocalDate.now(),
            totalFee,
            client,
            lawyer
    );

    //Save case
    if (!DataStore.addCase(newCase)) {
        throw new IllegalStateException("Cannot save case");}

    return newCase;       
    }

    //getters & setters
    public int getCaseID() { return caseID; }
    public String getCaseType() { return caseType; }
    public void setCaseType(String caseType) { this.caseType = caseType; }
    public String getOpponentName() { return opponentName; }
    public void setOpponentName(String opponentName) { this.opponentName = opponentName; }
    public String getOpponentID() { return opponentID; }
    public void setOpponentID(String opponentID) { this.opponentID = opponentID; }
    public String getCaseStatus() { return caseStatus; }
    public void setCaseStatus(String caseStatus) { this.caseStatus = caseStatus; }
    public LocalDate getOpeningDate() { return openingDate; }
    public double getTotalFee() { return totalFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }
    public Client getClient() { return client; }
    public Lawyer getLawyer() { return lawyer; }
    public void setLawyer(Lawyer lawyer) { this.lawyer = lawyer; }

    @Override
    public String toString() {
        return "Case{id=" + caseID + ", type=" + caseType + ", opponent=" + opponentName
                + ", status=" + caseStatus + ", opened=" + openingDate + ", fee=" + totalFee
                + ", client=" + client.getFullName() + ", lawyer=" + lawyer.getFullName() + "}";
    }
}
