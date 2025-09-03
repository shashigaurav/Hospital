package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Appointment {
    private Connection connection;
    private Scanner scanner;
    private Patient patient;
    private Doctor doctor;


     Appointment(Connection connection, Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
        this.patient = new Patient(this.connection,this.scanner);
        this.doctor = new Doctor(this.connection);
    }



    public void bookAppointment(){
         System.out.println("Enter the Patient Id:");
         int pId = scanner.nextInt();
         System.out.println("Enter the Doctor Id:");
         int dId = scanner.nextInt();
         System.out.println("Enter the Appointment Date (YYYY-MM-DD):");
         String appDate = scanner.next();

         if(patient.checkidByPatient(pId) && doctor.getidByDoctor(dId) ){

             if(checkAppointmentDate(dId,appDate,connection)){
                 String query = "INSERT INTO APPOINTMENTS(patient_id,doctor_id,appointment_date)values(?,?,?)";
                 try{
                     PreparedStatement preparedStatement = connection.prepareStatement(query);
                     preparedStatement.setInt(1,pId);
                     preparedStatement.setInt(2,dId);
                     preparedStatement.setString(3,appDate);

                     int rowAffacted = preparedStatement.executeUpdate();
                     if(rowAffacted>0){
                         System.out.println("Appointment Book Successfully:");

                     }

                 }catch (SQLException e){
                     e.printStackTrace();
                 }


             }else{
                 System.out.println("Doctor not avilable in this date !!!");
             }

         }else{
             System.out.println("Either Doctor and Patient Doesn't Exits !!!");
         }

    }
    public boolean checkAppointmentDate(int dId, String appDate,Connection connection){
        String query = "SELECT  COUNT(*) FROM APPOINTMENTS WHERE doctor_id = ? AND appointment_date = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,dId);
            preparedStatement.setString(2,appDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()){
                int c = resultSet.getInt(1);
                if(c==0){
                    return true;
                }else{
                    return false;
                }
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;

    }

    public void viewAppointment(){
         String query = "SELECT * FROM APPOINTMENTS WHERE id = ?";
         int appointmentId = scanner.nextInt();
         try{
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             preparedStatement.setInt(1,appointmentId);

             ResultSet resultSet = preparedStatement.executeQuery();

             if(resultSet.next()){
                 int id = resultSet.getInt("id");
                 String date = resultSet.getString("appointment_date");

                 System.out.println(id +" :"+ date);
             }else{
                 System.out.println("Invalid Id !!!");
             }

         }catch (SQLException e){
             e.printStackTrace();
         }
    }
}
