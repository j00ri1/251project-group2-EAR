package lawfirm;


public class UserAccount {

    // Roles used in the system
    public static final String ROLE_CLIENT = "Client";
    public static final String ROLE_LAWYER = "Lawyer";
    public static final String ROLE_MANAGER = "Manager";
    public static final String ROLE_SECRETARY = "Secretary";

    private int accountID;
    private String username;
    private String password;
    private String role;
    private boolean isActive;
    private int ownerID;   // clientID ,lawyerID , secretaryID of the person who owns this account

    public UserAccount(int accountID, String username, String password, String role,
                       boolean isActive, int ownerID) {
        this.accountID = accountID;
        this.username = username;
        this.password = password;
        this.role = role;
        this.isActive = isActive;
        this.ownerID = ownerID;
    }

    
    public static UserAccount login(String username, String password) {
        UserAccount account = DataStore.findAccountByUsername(username);
        if (account != null && account.password.equals(password) && account.isActive) {
            return account;
        }
        return null;
    }

    public void logout() {
        System.out.println(username + " logged out.");
    }

    
    public boolean checkPermission(String requiredRole) {
        return isActive && role.equals(requiredRole);
    }

    //  getters & setters 
    public int getAccountID() { return accountID; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean isActive) { this.isActive = isActive; }
    public int getOwnerID() { return ownerID; }

    @Override
    public String toString() {
        return "UserAccount{id=" + accountID + ", username=" + username + ", role=" + role
                + ", active=" + isActive + ", ownerID=" + ownerID + "}";
    }
}
