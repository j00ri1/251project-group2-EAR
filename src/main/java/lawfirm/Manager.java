package lawfirm;


public class Manager extends Lawyer {

    private int managerID;

    public Manager(int managerID, int lawyerID, String fullName, String nationalID,
                   String email, String phone) {
        super(lawyerID, fullName, nationalID, email, phone);
        this.managerID = managerID;
    }

    public int getManagerID() { return managerID; }

    @Override
    public String toString() {
        return "Manager{managerID=" + managerID + ", lawyerID=" + getLawyerID()
                + ", name=" + getFullName() + "}";
    }
}
