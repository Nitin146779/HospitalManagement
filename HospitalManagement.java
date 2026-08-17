import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {

    static final String URL = "jdbc:mysql://localhost:3306/hospital_management";
    static final String USER = "root";
    static final String PASSWORD = "alfa@1234";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("MySQL Connected Successfully!");

            while (true) {
                System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. Add Doctor");
                System.out.println("4. View Doctors");
                System.out.println("5. Add Appointment");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addPatient(con);
                        break;

                    case 2:
                        viewPatients(con);
                        break;

                    case 3:
                        addDoctor(con);
                        break;

                    case 4:
                        viewDoctors(con);
                        break;

                    case 5:
                        addAppointment(con);
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        con.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Connection Failed!");
            System.out.println(e.getMessage());
        }
    }

    static void addPatient(Connection con) throws SQLException {

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        String sql = "INSERT INTO patients(name, age, gender, phone, address) VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, gender);
        ps.setString(4, phone);
        ps.setString(5, address);

        ps.executeUpdate();

        System.out.println("Patient added successfully!");
    }

    static void viewPatients(Connection con) throws SQLException {

        String sql = "SELECT * FROM patients";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n===== PATIENTS =====");

        while (rs.next()) {
            System.out.println(
                "ID: " + rs.getInt("patient_id") +
                " | Name: " + rs.getString("name") +
                " | Age: " + rs.getInt("age") +
                " | Gender: " + rs.getString("gender") +
                " | Phone: " + rs.getString("phone")
            );
        }
    }

    static void addDoctor(Connection con) throws SQLException {

        System.out.print("Enter doctor name: ");
        String name = sc.nextLine();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        String sql = "INSERT INTO doctors(name, specialization, phone) VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, specialization);
        ps.setString(3, phone);

        ps.executeUpdate();

        System.out.println("Doctor added successfully!");
    }

    static void viewDoctors(Connection con) throws SQLException {

        String sql = "SELECT * FROM doctors";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n===== DOCTORS =====");

        while (rs.next()) {
            System.out.println(
                "ID: " + rs.getInt("doctor_id") +
                " | Name: " + rs.getString("name") +
                " | Specialization: " + rs.getString("specialization") +
                " | Phone: " + rs.getString("phone")
            );
        }
    }

    static void addAppointment(Connection con) throws SQLException {

        System.out.print("Enter patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter doctor ID: ");
        int doctorId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter appointment time (HH:MM:SS): ");
        String time = sc.nextLine();

        System.out.print("Enter reason: ");
        String reason = sc.nextLine();

        String sql = "INSERT INTO appointments(patient_id, doctor_id, appointment_date, appointment_time, reason) VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, patientId);
        ps.setInt(2, doctorId);
        ps.setDate(3, Date.valueOf(date));
        ps.setTime(4, Time.valueOf(time));
        ps.setString(5, reason);

        ps.executeUpdate();

        System.out.println("Appointment added successfully!");
    }
}