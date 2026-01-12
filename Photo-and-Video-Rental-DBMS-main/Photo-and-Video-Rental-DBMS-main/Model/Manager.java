package Model;

import Controller.AddNewAccount;
import Controller.Operation;
import java.util.Scanner;

public class Manager extends User {
    
    private Operation[] operations = new Operation[] {
        new AddNewAccount(1)
    };
    
    public Manager() {
        super();
    }
    
    @Override
    public void showList(Database database, Scanner s) {
        System.out.println("\n==Manager Menu==");
        System.out.println("1. Repair Equipment");
        System.out.println("2. View Equipment");
        System.out.println("3. Update Equipment");
        System.out.println("4. Delete Equipment");
        System.out.println("5. Add Employee");
        System.out.println("6. Show Rents");
        System.out.println("7. Quit \n");
    
    int i = s.nextInt() - 1;
    if (i >= 0 && i < operations.length){
        operations[i].operation(database, s, this);
    } else {
        System.out.println("Invalid option!");
    }
    operations[i].operation(database, s, this);
    
}

}
