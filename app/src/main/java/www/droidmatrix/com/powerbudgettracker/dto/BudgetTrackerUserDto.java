package www.droidmatrix.com.powerbudgettracker.dto;

public class BudgetTrackerUserDto {

    private String email;
    private String id;
    private String password;

    public BudgetTrackerUserDto(String email, String id, String password) {
        this.email = email;
        this.id = id;
        this.password = password;
    }

    public BudgetTrackerUserDto() {
    }

    public BudgetTrackerUserDto(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
