package lawfirm;


public class Secretary {

    private int secretaryID;
    private String fullName;
    private String nationalID;
    private String email;
    private String phone;

    public Secretary(int secretaryID, String fullName, String nationalID, String email, String phone) {
        this.secretaryID = secretaryID;
        this.fullName = fullName;
        this.nationalID = nationalID;
        this.email = email;
        this.phone = phone;
    }

    // getters & setters 
    public int getSecretaryID() { return secretaryID; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getNationalID() { return nationalID; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "Secretary{id=" + secretaryID + ", name=" + fullName + "}";
    }
}
