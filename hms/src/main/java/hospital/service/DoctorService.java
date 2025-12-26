package hospital.service;

import hospital.model.Doctor;

import java.util.List;

public class DoctorService {

    public static Doctor findDoctorBySpecialization(
            List<Doctor> doctors, String specialization) {

        for (Doctor d : doctors) {
            if (d.getSpecialization().equalsIgnoreCase(specialization)) {
                return d;
            }
        }
        return doctors.isEmpty() ? null : doctors.get(0);
    }
}
