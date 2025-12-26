package hospital.model;

public class Doctor implements User {

    private final String name;
    private final String username;
    private final String password;
    private final String specialization;

    public Doctor(String name, String username, String password, String specialization) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.specialization = specialization;
    }

    @Override
    public String getName() { return name; }

    @Override
    public String getUsername() { return username; }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getRole() { return "Doctor"; }

    public String getSpecialization() { return specialization; }
}
