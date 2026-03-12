package crud;

import java.sql.*;
import db.*;

public class saveProduct {
    int id, price;
    String name;
    saveProduct(int id, String name, int price){
        this.id = id;
        this.price = price;
        this.name = name;
    }

    public void save(){
        Connection conn = SqlConnect.returnConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("insert into products (id, name, price) values (?,?,?)");
            pst.setInt(1, this.id);
            pst.setString(2, name);
            pst.setInt(3, this.price);
            
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }

    public static void main(String[] args) {
        saveProduct obj = new saveProduct(1, "pen", 10);
        obj.save();
    }
}
