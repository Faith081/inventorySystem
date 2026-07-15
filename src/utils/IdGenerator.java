package utils;

public class IdGenerator {

    private int usercounter = 0;
    private int stockCounter = 0;
    private int inventoryCounter = 0;



    public String generateUserCounter(){
        usercounter++;
        return "USER" + String.format("%03d",  usercounter);

    }



    public String generateStockCounter(){
        stockCounter++;
        return "Stock" + String.format("%03d",  stockCounter);
    }



    public  String generateInventoryCounter(){
        inventoryCounter++;
        return "INVEN" + String.format("%03d",  inventoryCounter);
    }

}
