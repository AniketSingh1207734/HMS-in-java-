package hospital.model;

public class Patient implements User {

    private final String name;
    private final String username;
    private final String password;
    private final String disease;   // ✅ NEW

    public Patient(String name, String username, String password, String disease) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.disease = disease;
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
        return "Patient";
    }

    // ✅ Used by PatientDashboardController
    public String getDisease() {
        return disease;
    }
}
