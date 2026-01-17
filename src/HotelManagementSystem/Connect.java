package HotelManagementSystem;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {
    Connection connection;
    Statement statement;

    public Connect(){

        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hms", "root", "1234");
            statement = connection.createStatement();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
