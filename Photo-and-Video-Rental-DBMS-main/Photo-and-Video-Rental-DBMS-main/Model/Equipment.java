package Model;

public class Equipment {
    private int equipmentID;
    private Manager manager;
    private Repairman repairman;
    private int rentalID;
    private int managerID;
    private int repairID;
    private String equipmentName;
    private String rentalStatus;
    private String dropOff;
    private String pickUp;
    
    public Equipment(int equipmentID, int rentalID, int managerID, int repairID, String equipmentName, String rentalStatus, String dropOff, String pickUp){
        this.equipmentID = equipmentID;
        this.rentalID = rentalID;
        this.managerID = managerID;
        this.repairID = repairID;
        this.equipmentName = equipmentName;
        this.rentalStatus = rentalStatus;
        this.dropOff = dropOff;
        this.pickUp = pickUp;
    }
    
    public int getID(){
        return equipmentID;
    }
    
    public void setID(int equipmentID){
        this.equipmentID = equipmentID;
    }
    
    public String getName(){
        return equipmentName;
    }
    
    public void setName(String equipmentName){
        this.equipmentName = equipmentName;
    }
    
    public String getStatus(){
        return rentalStatus;
    }
    
    public void setStatus(String rentalStatus){
        this.rentalStatus = rentalStatus;
    }
    
    public String getDropOff(){
        return dropOff;
    }
    
    public void setDropOff(String dropOff){
        this.dropOff = dropOff;
    }
    
    public String getPickUp(){
        return pickUp;
    }
    
    public void setPickUp(String pickUp){
        this.pickUp = pickUp;
    }
}
