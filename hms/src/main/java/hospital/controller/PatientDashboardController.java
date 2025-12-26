package hospital.controller;

import hospital.model.Patient;
import hospital.model.Doctor;
import hospital.util.DiseaseMapper;
import hospital.service.DoctorService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.List;

public class PatientDashboardController {

    @FXML
    private Label nameLabel;

    @FXML
    private Label diseaseLabel;

    @FXML
    private Label doctorLabel;

    // ✅ THIS IS THE CORRECT METHOD
    public void init(Patient patient, List<Doctor> doctors) {

        nameLabel.setText("Welcome " + patient.getName());
        diseaseLabel.setText("Diagnosed with: " + patient.getDisease());

        String specialization =
                DiseaseMapper.mapToSpecialization(patient.getDisease());

        Doctor assigned =
                DoctorService.findDoctorBySpecialization(doctors, specialization);

        if (assigned != null) {
            doctorLabel.setText(
                    "Assigned Doctor: Dr. " + assigned.getName()
                            + " (" + assigned.getSpecialization() + ")"
            );
        } else {
            doctorLabel.setText("Assigned Doctor: Not Available");
        }
    }
}
