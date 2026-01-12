package Controller;

import java.util.Scanner;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

import Model.Database;
import Model.Manager;
import Model.Customer;
import Model.Repairman;
import Model.User;

public class Main {
    
    public static void main(String[] args){
        Database database = new Database();
        Scanner s = new Scanner(System.in);
        
        System.out.println("Welcome to Photo and Video Rental System!");
        System.out.println("Enter your email:\n(-1) to create new account");
        String email = s.next();
        System.out.println("Enter password:");
        String password = s.next();
        
        ArrayList <User> users = new ArrayList<>();
        
        try{
            String select = "SELECT * FROM `User`;";
            ResultSet rs = database.getStatement().executeQuery(select);
            while (rs.next()){
                User user;
                int ID = rs.getInt("ID");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String em = rs.getString("email");
                String phoneNumber = rs.getString("phone");
                String pass = rs.getString("password");
                int type = rs.getInt("Type");
                switch(type){
                    case 0:
                        user = new Customer();
                        break;
                    case 1:
                        user = new Manager();
                        break;
                    case 2:
                        user = new Repairman();
                        break;
                    default:
                        user = new Customer();
                        break;
                }
                user.setID(ID);
                user.setFirstName(firstName);
                user.setLastName(lastName);
                user.setEmail(em);
                user.setPhoneNumber(phoneNumber);
                user.setPassword(pass);
                
                users.add(user);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        
        for (User u : users){
            if (u.getEmail().equals(email) && u.getPassword().equals(password)){
                System.out.println("Welcome " + u.getFirstName() + "!");
                u.showList(database, s);
            }
        }
        
    }
}
