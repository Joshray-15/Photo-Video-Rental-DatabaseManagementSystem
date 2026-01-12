package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private String user = "root";
    private String password = "abc123D4";
    private String url = "jdbc:mysql://127.0.0.1:3306/equipment_rental_db";
    private Statement statement;
    
    public Database(){
        try{
            Connection connection = DriverManager.getConnection(url, user, password);
            statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    public Statement getStatement(){
        return statement;
    }
    
}
