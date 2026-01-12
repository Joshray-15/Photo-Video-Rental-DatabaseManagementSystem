package Controller;

import Model.Database;
import Model.User;
import java.util.Scanner;
import java.sql.SQLException;
import java.sql.ResultSet;

public class AddNewAccount implements Operation{
    
    private int accType;
    
    public AddNewAccount(int accType){
        this.accType = accType;
    }
    
    @Override
    public void operation(Database database, Scanner s, User user){
        System.out.println("Enter First Name:");
        String firstName = s.next();
        System.out.println("Enter Last Name:");
        String lastName = s.next();
        System.out.println("Enter Email:");
        String email = s.next();
        System.out.println("Enter Phone Number:");
        String phone = s.next();
        System.out.println("Enter Password:");
        String password = s.next();
        System.out.println("Confirm Password:");
        String confirmPassword = s.next();
        while (!password.equals(confirmPassword)){
            System.out.println("Password doesn't match");
            System.out.println("Enter Password:");
            password = s.next();
            System.out.println("Confirm Password:");
            confirmPassword = s.next();
        }
        
        try{
            ResultSet rs = database.getStatement().executeQuery("SELECT COUNT (*);");     
            rs.next();
            int ID = rs.getInt("COUNT(*)")-1;
            
            String insert = "INSERT INTO User (FirstName, LastName, Email, PhoneNumber, Password) " +
                "VALUES ('" + firstName + "', '" + lastName + "', '" + email + "', '" + phone + "', '" + password + "')";
                database.getStatement().executeUpdate(insert);
                System.out.println("✅ Account created successfully!");

            
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
