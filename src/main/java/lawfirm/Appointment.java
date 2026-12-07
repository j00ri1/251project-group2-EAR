package lawfirm;

import java.time.LocalDate;
import java.time.LocalTime;


public class Appointment {

    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_CONFIRMED = "Confirmed";
    public static final String STATUS_CANCELLED = "Cancelled";

    private int appointmentID;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String status;
    private String caseType;
    private String appointmentDetails;

    
    private Client client;
    private Lawyer lawyer;

    public Appointment(int appointmentID, LocalDate appointmentDate, LocalTime appointmentTime,
                       String status, String caseType, String appointmentDetails,
                       Client client, Lawyer lawyer) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.caseType = caseType;
        this.appointmentDetails = appointmentDetails;
        this.client = client;
        this.lawyer = lawyer;
    }

    
    public static Appointment bookAppointment(Client client, String caseType, LocalDate date,
                                              LocalTime time, String details) {
        
        return null;
        
    }

    //getters & setters
    public int getAppointmentID() { return appointmentID; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDate appointmentDate) { this.appointmentDate = appointmentDate; }
    public LocalTime getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(LocalTime appointmentTime) { this.appointmentTime = appointmentTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCaseType() { return caseType; }
    public String getAppointmentDetails() { return appointmentDetails; }
    public Client getClient() { return client; }
    public Lawyer getLawyer() { return lawyer; }

    @Override
    public String toString() {
        return "Appointment{id=" + appointmentID + ", date=" + appointmentDate + ", time="
                + appointmentTime + ", status=" + status + ", caseType=" + caseType
                + ", client=" + client.getFullName() + ", lawyer=" + lawyer.getFullName() + "}";
    }
}
