package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {


    private Connection connection;


    public Doctor(Connection connection){
        this.connection = connection;

    }

    public  void  viewDoctor(){
        String query ="SELECT * FROM DOCTORS";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String department = resultSet.getString("department");

                System.out.println("|"+id +" :"+name+" "+ department);
            }

        }catch(SQLException e){
            e.printStackTrace();;

        }
    }

    public boolean getidByDoctor(int id){
        String query = "SELECT * FROM DOCTORS WHERE id =?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
             ResultSet resultSet = preparedStatement.executeQuery();
             if(resultSet.next()){
                 return true;
             }else {
                 return false;
             }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
