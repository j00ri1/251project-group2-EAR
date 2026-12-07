package lawfirm;

import java.time.LocalDate;
import java.time.LocalTime;


public class Hearing {

    private int hearingID;
    private LocalDate hearingDate;
    private LocalTime hearingTime;
    private String courtDetails;

   
    private Case legalCase;

    public Hearing(int hearingID, LocalDate hearingDate, LocalTime hearingTime,
                   String courtDetails, Case legalCase) {
        this.hearingID = hearingID;
        this.hearingDate = hearingDate;
        this.hearingTime = hearingTime;
        this.courtDetails = courtDetails;
        this.legalCase = legalCase;
    }

   
    public static Hearing assignHearing(int caseID, LocalDate date, LocalTime time,
                                        String courtDetails) {
        
        return null;
        
    }

    /** Sends a notification to the client of the case and returns the message */
    public String notifyClient() {
        String msg = "Dear " + legalCase.getClient().getFullName() + ", a hearing for case #"
                + legalCase.getCaseID() + " is scheduled on " + hearingDate + " at "
                + hearingTime + " (" + courtDetails + ").";
        System.out.println("[Notification] " + msg);
        return msg;
    }

    //getters & setters 
    public int getHearingID() { return hearingID; }
    public LocalDate getHearingDate() { return hearingDate; }
    public void setHearingDate(LocalDate hearingDate) { this.hearingDate = hearingDate; }
    public LocalTime getHearingTime() { return hearingTime; }
    public void setHearingTime(LocalTime hearingTime) { this.hearingTime = hearingTime; }
    public String getCourtDetails() { return courtDetails; }
    public void setCourtDetails(String courtDetails) { this.courtDetails = courtDetails; }
    public Case getCase() { return legalCase; }

    @Override
    public String toString() {
        return "Hearing{id=" + hearingID + ", caseID=" + legalCase.getCaseID() + ", date="
                + hearingDate + ", time=" + hearingTime + ", court=" + courtDetails + "}";
    }
}
