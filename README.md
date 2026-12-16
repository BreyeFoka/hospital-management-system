# Hospital management system

A desktop app in Java Swing with a MySQL database for running a small hospital. Five kinds of staff log in (admin, doctor, nurse, pharmacist and receptionist), and each sees the screens for their own work: patients, consultations, lab tests, prescriptions, the pharmacy stock and billing.

## Features

- Login for five roles: admin, doctor, nurse, pharmacist and receptionist, each with its own dashboard
- Register, update and search patients
- Add staff and assign them to patients, wards or tasks
- Book consultations and keep the doctor's notes
- Request lab tests and record the results
- Track the pharmacy stock, prescriptions and what was dispensed
- Create bills and keep each patient's payment history

Everything is stored in MySQL.

## Project structure

```
HospitalManagementSystem/
├── src/                # Java source code (organized by feature)
│   ├── auth/           # Authentication and user session
│   ├── billing/        # Billing forms and services
│   ├── consultations/  # Consultations management
│   ├── db/             # Database connection
│   ├── lab/            # Lab forms and services
│   ├── menu/           # Dashboards for each role
│   ├── model/          # Data models (Patient, User, etc.)
│   ├── patient/        # Patient management
│   ├── pharmacy/       # Pharmacy management
│   ├── prescriptions/  # Prescription management
│   ├── staff/          # Staff management
│   └── treatment/      # Treatment management
├── bin/                # Compiled Java class files
├── hospital_db.sql # SQL script for database setup
└── README.md           # Project documentation
```


## Getting started

### Prerequisites

- [Java Development Kit (JDK) 8+](https://adoptopenjdk.net/)
- [MySQL Server](https://dev.mysql.com/downloads/mysql/) or compatible database

### Setup instructions

1. Clone the Repository
   ```sh
   git clone <repository-url>
   cd <project-directory>
   ```
2. Database Setup
   - Open MySQL Workbench or your preferred SQL client.
   - Import `hospital_db.sql` to create the database and tables.
3. Get the MySQL driver
   - Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) and put the jar in `HospitalManagementSystem/lib/` (the Eclipse classpath expects `lib/mysql-connector-j-9.3.0.jar`).
4. Configure the connection (optional)
   - The app reads `HMS_DB_URL`, `HMS_DB_USER` and `HMS_DB_PASSWORD`, and defaults to `jdbc:mysql://localhost:3306/hospital_db` as `root` with no password.
5. Compile and run
   - From the `HospitalManagementSystem` directory:
     ```sh
     javac -d bin $(find src -name '*.java')
     java -cp "bin:lib/*" auth.LoginForm     # use "bin;lib/*" on Windows
     ```
   - `auth.LoginForm` opens the login screen; `MainMenu` opens the main menu directly.

## Checks

GitHub Actions compiles every source file on each push. There are no automated tests yet.

## Usage

1. Login:
   - Enter your credentials on the login screen. Each user role will see a custom dashboard.
2. Navigation:
   - Use the sidebar or main menu to access different modules (Patients, Staff, Billing, Lab, Pharmacy, etc.).
3. Forms & Actions:
   - Add, update, or search for records using the provided forms.
   - Assign staff, generate bills, request lab tests, and manage prescriptions as needed.
4. Logout:
   - Always log out after your session for security.

Start MySQL before you open the app.


## License
This project is for educational purposes only.
