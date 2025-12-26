package hospital.model;

public class Staff implements User {

    private final String name;
    private final String username;
    private final String password;
    private final String department;

    public Staff(String name, String username, String password, String department) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.department = department;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getRole() {
        return "Staff";
    }

    public String getDepartment() {
        return department;
    }
}
