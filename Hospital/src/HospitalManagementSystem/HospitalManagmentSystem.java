package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagmentSystem {

    private static  final String url  = "jdbc:mysql://localhost:3306/hospital";
    private static final String user = "root";

    private static final String password = "root";

    public static void main(String[] args) {

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();

        }
        Scanner scanner = new Scanner(System.in);

        try{

            Connection connection = DriverManager.getConnection(url,user,password);

            Patient patient = new Patient(connection,scanner);
            Doctor doctor = new Doctor(connection);
            Appointment book = new Appointment(connection,scanner);

            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM :");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patient");
                System.out.println("3, View Doctor");
                System.out.println("4. Book Appointment");
                System.out.println("5. View Appointment");
                System.out.println("6. Exits");

                System.out.println("Enter the number in upper choice:");

                int choice = scanner.nextInt();
                switch (choice){
                    case 1:
                        //add patient
                        patient.addPatient();
                        break;

                   case 2:
                        // view patient
                        patient.viewPatient();
                        break;

                    case 3:
                        // view doctor
                        doctor.viewDoctor();
                        break;

                    case 4:
                        //book appointment
                        book.bookAppointment();
                        break;


                    case 5:
                        // view appointment
                        book.viewAppointment();
                        break;
                    case 6:
                        // exits
                        return;

                    default:
                        System.out.println("Enter Valid choice!!!: ");
                        break;

                }
            }
        }catch(SQLException e){
            e.printStackTrace();

        }
    }






}
