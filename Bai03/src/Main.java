import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++){
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String type = parts[0];
            String id = parts[1];
            String name = parts[2];
            double baseSalary = Double.parseDouble(parts[3]);

            if (type.equals("O")){
                employees.add(new OfficeWorker(id,name,baseSalary));
            }
            else if (type.equals("T")){
                int overtimeHours = Integer.parseInt(parts[4]);
                employees.add(new Technician(id,name,baseSalary,overtimeHours));
            }


        }
        scanner.close();
        double totalPay = 0;
        for(Employee emp : employees){
            System.out.println(emp.getName() + " - Pay: " + emp.calculatePay());
            emp.work();
            System.out.println();
            totalPay += emp.calculatePay();
        }
        System.out.println("Total pay: " + totalPay);
    }
}
