package Model;

import java.util.Scanner;

public class Repairman extends User {
    
    public Repairman(){
        super();
    }
    
    @Override
    public void showList(Database database, Scanner s){
        System.out.println("\n=== Repairman Menu ===");
        System.out.println("1. View All Equipment");
        System.out.println("2. View Equipment Needing Repair");
        System.out.println("3. Update Repair Status");
        System.out.println("4. Mark Equipment as Repaired");
        System.out.println("5. View My Assigned Repairs");
        System.out.println("6. Quit\n");
    }
    
}
