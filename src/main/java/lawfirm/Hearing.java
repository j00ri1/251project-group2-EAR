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
        // Check required fields
        if (date == null || time == null || courtDetails == null || courtDetails.isBlank()) {
            throw new IllegalArgumentException("Missing fields");
        }

        // Check date is not in the past
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Hearing date cannot be in the past");
        }

        // Check case exists
        Case legalCase = DataStore.findCaseByID(caseID);
        if (legalCase == null) {
            throw new IllegalArgumentException("Case not found");
        }

        // Check case is not closed
        if (Case.STATUS_CLOSED.equalsIgnoreCase(legalCase.getCaseStatus())) {
            throw new IllegalArgumentException("Cannot assign hearing to a closed case");
        }

        // Check for duplicate hearing at the same date and time for the same case
        for (int i = 0; i < DataStore.hearingCount; i++) {
            Hearing existing = DataStore.hearings[i];
            if (existing.getCase().getCaseID() == caseID
                    && existing.getHearingDate().equals(date)
                    && existing.getHearingTime().equals(time)) {
                throw new IllegalArgumentException("Hearing already scheduled at this date and time");
            }
        }

        // Create and save hearing
        int hearingID = DataStore.nextHearingID();
        Hearing newHearing = new Hearing(hearingID, date, time, courtDetails, legalCase);

        if (!DataStore.addHearing(newHearing)) {
            throw new IllegalStateException("Cannot save hearing");
        }

        return newHearing;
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
