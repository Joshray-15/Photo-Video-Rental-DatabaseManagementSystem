package Model;

import java.util.Scanner;

public class Customer extends User {
    
    public Customer(){
        super();
    }
    
    @Override
    public void showList(Database database, Scanner s){
        System.out.println("\n1. View Equipment");
        System.out.println("2. Rent Equipment");
        System.out.println("3. Return Equipment");
        System.out.println("4. Show my Rents");
        System.out.println("5. Edit my Data");
        System.out.println("6. Quit\n");
    }
}
