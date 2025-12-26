package hospital.controller;

import hospital.model.Staff;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StaffDashboardController {

    @FXML private Label nameLabel;
    @FXML private Label departmentLabel;
    @FXML private Label countLabel;

    public void init(Staff staff) {
        nameLabel.setText("Staff: " + staff.getName());
        departmentLabel.setText("Department: " + staff.getDepartment());

        countLabel.setText("Doctors: 15 | Staff: 30 | Patients: 50");
    }
}
