package hospital.util;

import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.model.Staff;
import hospital.model.User;

public class UserFactory {

    public static User create(String[] data) {

        String role     = data[0].trim();
        String name     = data[1].trim();
        String username = data[2].trim();
        String password = data[3].trim();
        String extra    = data[4].trim();

        return switch (role) {
            case "doctor"  -> new Doctor(name, username, password, extra);
            case "patient" -> new Patient(name, username, password, extra);
            case "staff"   -> new Staff(name, username, password, extra);
            default -> throw new IllegalArgumentException("Invalid user type: " + role);
        };
    }
}
