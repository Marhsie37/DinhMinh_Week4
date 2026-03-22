import java.util.*;

public class Main {
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    int n = Integer.parseInt(scanner.nextLine());
    List<Student> students = new ArrayList<>();
    for (int i = 0; i < n; i++){
        String line = scanner.nextLine();
        String[] parts = line.split(" ");
        String id = parts[0];
        String name = parts[1];
        double gpa = Double.parseDouble(parts[2]);
        students.add(new Student(id, name, gpa));
    } 
    scanner.close();

    students.removeIf(student -> student.getGpa() < 5.0);
    System.out.println("After removing GPA < 5.0:");
    for (Student s : students) {
        System.out.println(s);
        }
    System.out.println();
    students.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
    System.out.println("After sorting by name:");
    for (Student s : students) {
        System.out.println(s);
        }
    System.out.println();
    Operation<Double> add = (a, b) -> a + b;
        
    Operation<Double> subtract = (a, b) -> a - b;
        
    Operation<Double> multiply = (a, b) -> a * b;
        
    Operation<Double> divide = (a, b) -> {
            if (b == 0) {
                System.out.println("Lỗi: Không thể chia cho 0!");
                return null;
            }
            return a / b;
        };
    double x = 10.0;
    double y = 3.0;
        
    System.out.println("Testing Operations:");
    System.out.println(x + " + " + y + " = " + add.execute(x, y));
    System.out.println(x + " - " + y + " = " + subtract.execute(x, y));
    System.out.println(x + " * " + y + " = " + multiply.execute(x, y));
    System.out.println(x + " / " + y + " = " + divide.execute(x, y));
    }
}
