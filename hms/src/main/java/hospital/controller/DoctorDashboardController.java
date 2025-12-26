package hospital.controller;

import hospital.model.Doctor;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.chart.PieChart;

public class DoctorDashboardController {

    @FXML
    private Label nameLabel;

    @FXML
    private Label specializationLabel;

    @FXML
    private PieChart diseaseChart;

    public void init(Doctor doctor) {
        nameLabel.setText("Welcome Dr. " + doctor.getName());
        specializationLabel.setText("Specialization: " + doctor.getSpecialization());

        diseaseChart.getData().clear();
        diseaseChart.getData().add(new PieChart.Data("Hypertension", 12));
        diseaseChart.getData().add(new PieChart.Data("Diabetes", 8));
        diseaseChart.getData().add(new PieChart.Data("Asthma", 6));
    }
}
