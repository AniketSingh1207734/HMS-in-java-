package hospital.util;

public class DiseaseMapper {

    public static String mapToSpecialization(String disease) {

        if (disease == null) {
            return "General Medicine";
        }

        return switch (disease) {
            case "Diabetes", "Thyroid Disorder" -> "Endocrinology";
            case "Asthma" -> "Pulmonology";
            case "Hypertension", "Heart Disease" -> "Cardiology";
            case "Migraine", "Depression" -> "Neurology";
            case "Arthritis", "Back Pain", "Fracture" -> "Orthopedics";
            case "Skin Allergy" -> "Dermatology";
            case "Gastritis" -> "Gastroenterology";
            default -> "General Medicine";
        };
    }
}
