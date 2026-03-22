import java.util.*;
public class WarehouseManagementSystem{
    public static void main(String[] args){
        Warehouse<Food> foodWarehouse = new Warehouse<>("Kho thuc pham");
        Warehouse<Electronics> electronicWarehouse = new Warehouse<>("Kho Dien Tu");
        System.out.println("Nhap kho:");
        Food milk = new Food("F001", "Sua tuoi", "15/04/2026");
        Food rice = new Food("F002", "Gao ST25", "30/12/2026");
        Food meat = new Food("F003", "Thit bo", "25/03/2026");
        foodWarehouse.addItem(milk);
        foodWarehouse.addItem(rice);
        foodWarehouse.addItem(meat);

        Electronics tv = new Electronics("E001", "Smart TV 4K", 24);
        Electronics phone = new Electronics("E002", "Iphone", 12);
        Electronics laptop = new Electronics("E003", "Laptop Gaming", 36);
        
        electronicWarehouse.addItem(tv);
        electronicWarehouse.addItem(phone);
        electronicWarehouse.addItem(laptop);

        System.out.println("Kiem ke sau khi nhap:");
        foodWarehouse.inventory();
        electronicWarehouse.inventory();

        System.out.println("Xuat kho:");
        foodWarehouse.removeItem("F001"); 
        electronicWarehouse.removeItem("E002");
        electronicWarehouse.removeItem("E999");//san pham ko ton tai

        System.out.println("Kiem ke sau khi xuat kho");
        
        foodWarehouse.inventory();
        electronicWarehouse.inventory();
        System.out.println("Finding Product");
        
        List<Food> foundFoods = foodWarehouse.searchByName("gao");
        System.out.println("Ket qua tim kiem 'gao' trong kho thuc pham:");
        for (Food food : foundFoods) {
            System.out.println("  - " + food.getName() + " (" + food.getExpiryInfo() + ")");
        }
        List<Electronics> foundElectronics = electronicWarehouse.searchByName("laptop");
        System.out.println("Ket qua tim kiem 'laptop' trong kho dien tu: " );
        for (Electronics electronic : foundElectronics) {
            System.out.println("  - " + electronic.getName() + " (" + electronic.getExpiryInfo() + ")");
        }
    }
}