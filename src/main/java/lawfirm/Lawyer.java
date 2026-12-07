package lawfirm;


public class Lawyer {

    private int lawyerID;
    private String fullName;
    private String nationalID;
    private String email;
    private String phone;

    public Lawyer(int lawyerID, String fullName, String nationalID, String email, String phone) {
        this.lawyerID = lawyerID;
        this.fullName = fullName;
        this.nationalID = nationalID;
        this.email = email;
        this.phone = phone;
    }

    // getters & setters 
    public int getLawyerID() { return lawyerID; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getNationalID() { return nationalID; }
    public void setNationalID(String nationalID) { this.nationalID = nationalID; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "Lawyer{id=" + lawyerID + ", name=" + fullName + ", nationalID=" + nationalID
                + ", email=" + email + ", phone=" + phone + "}";
    }
}
