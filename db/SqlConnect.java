package db;
import java.sql.*;

public class SqlConnect{

    public static Connection returnConnection(){
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/psgtech_mca", "root", "Karthi@psg");
            System.out.println("Connection successfull");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return conn;
    }


}