package hospital.controller;

import hospital.model.User;
import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.model.Staff;
import hospital.service.AuthService;
import hospital.service.UserService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    private List<User> users;

    @FXML
    public void initialize() {
        users = UserService.loadUsers();
        System.out.println("Users loaded in initialize(): " + users.size());
    }

    @FXML
    private void handleLogin() {

        User user = AuthService.authenticate(
                usernameField.getText(),
                passwordField.getText(),
                users
        );

        if (user == null) {
            System.out.println("Invalid login");
            return;
        }

        System.out.println("Login successful, role = " + user.getRole());

        try {
            Stage stage =
                    (Stage) usernameField.getScene().getWindow();

            FXMLLoader loader;
            Scene scene;

            // ---------------- DOCTOR ----------------
            if (user instanceof Doctor doctor) {

                loader = new FXMLLoader(
                        getClass().getResource("/doctor_dashboard.fxml")
                );
                scene = new Scene(loader.load());

                DoctorDashboardController controller =
                        loader.getController();
                controller.init(doctor);

                stage.setScene(scene);
            }

            // ---------------- PATIENT ----------------
            else if (user instanceof Patient patient) {

                loader = new FXMLLoader(
                        getClass().getResource("/patient_dashboard.fxml")
                );
                scene = new Scene(loader.load());

                PatientDashboardController controller =
                        loader.getController();

                List<Doctor> doctors = users.stream()
                        .filter(u -> u instanceof Doctor)
                        .map(u -> (Doctor) u)
                        .collect(Collectors.toList());

                controller.init(patient, doctors);

                stage.setScene(scene);
            }

            // ---------------- STAFF ----------------
            else if (user instanceof Staff staff) {

                loader = new FXMLLoader(
                        getClass().getResource("/staff_dashboard.fxml")
                );
                scene = new Scene(loader.load());

                StaffDashboardController controller =
                        loader.getController();
                controller.init(staff);

                stage.setScene(scene);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

