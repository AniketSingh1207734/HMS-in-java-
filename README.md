# Hospital Management System (JavaFX)

A role-based Hospital Management System built using Java and JavaFX.  
The application demonstrates clean MVC architecture, role-specific dashboards, and file-based persistence.  
This project was developed and tested on Linux using terminal-based compilation.

---

## Features

- JavaFX graphical user interface
- Role-based authentication (Doctor, Patient, Staff)
- Separate dashboards for each role
- Rule-based doctor assignment for patients
- File-based user storage using `users.txt`
- Clean MVC architecture
- Linux compatible (CLI build and run)

---

## Project Architecture

hospital-management-system/
├── src/
│   └── main/
│       ├── java/
│       │   └── hospital/
│       │       ├── controller/
│       │       ├── model/
│       │       ├── service/
│       │       └── util/
│       └── resources/
│           ├── login.fxml
│           ├── doctor_dashboard.fxml
│           ├── patient_dashboard.fxml
│           ├── staff_dashboard.fxml
│           └── users.txt
├── screenshots/
├── README.md
└── .gitignore

---

## Role-Based Dashboards

### Doctor Dashboard
- Displays doctor name and specialization
- Shows patient distribution using charts

### Patient Dashboard
- Displays patient details and diagnosed disease
- Automatically assigns a doctor based on disease–specialization mapping

### Staff Dashboard
- Displays staff name and department
- Shows hospital overview metrics

---

## Demo Login Credentials

### Doctor
Username: doctor1  
Password: doc123  

### Patient
Username: patient1  
Password: patient123  

### Staff
Username: staff1  
Password: staff123  

---

## User Data Format

All users are stored in a single CSV file using a role-based schema:

role,name,username,password,extra

- Doctor → extra = specialization  
- Patient → extra = disease  
- Staff → extra = department  

This approach keeps data management simple while allowing role-specific behavior through polymorphic models.

---

## Build and Run (Linux / Terminal)

### Install JavaFX
sudo apt install openjfx

### Compile
rm -rf out  
mkdir out  

javac \
--module-path /usr/share/openjfx/lib \
--add-modules javafx.controls,javafx.fxml \
-d out $(find src/main/java -name "*.java")

### Copy Resources
cp src/main/resources/* out/

### Run
java \
--module-path /usr/share/openjfx/lib \
--add-modules javafx.controls,javafx.fxml \
-cp out hospital.MainApp

---

## Technologies Used

- Java 17
- JavaFX
- MVC Architecture
- File-based persistence
- Linux (Ubuntu)

---

## Purpose

This project was initially developed as a college assignment and later refined as a complete JavaFX application for GitHub.  
It demonstrates strong fundamentals in Java, UI development, and software architecture, and complements work in robotics and systems programming.

---

## Screenshots

Application screenshots are available in the screenshots/ directory.

---

## License

This project is intended for educational and demonstration purposes.
