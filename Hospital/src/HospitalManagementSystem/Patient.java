package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient(){
        System.out.print("Enter the name of Patient: ");
        String name = scanner.next();

        System.out.print("Enter the age of Patient: ");
        int age = scanner.nextInt();

        System.out.print("Enter the gender of Patient: ");
        String gender = scanner.next();

        try{
            String query = "INSERT INTO PATIENTS (name,age,gender)values(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);
            int affectedRow = preparedStatement.executeUpdate();
            if(affectedRow>0){
                System.out.println("Patient Added Successfully !");
            }else{
                System.out.println("Failed !");
            }


        }catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void viewPatient(){
        String query = "SELECT * FROM PATIENTS";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("Patients Details:");

            while(resultSet.next()){

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");

                System.out.println( "|"+id +"|"+ name +"|"+ age +"|"+ gender +"|");

            }


        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean checkidByPatient(int id) {
        String query = "SELECT * FROM PATIENTS WHERE id = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
