import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        Integer[] intArray = {5, 1, 3, 2};
        System.out.println("Truoc khi sap xep (Integer): " + Arrays.toString(intArray));
        ArrayUtils.sort(intArray);
        System.out.println("Sau khi sap xep: " + Arrays.toString(intArray));
        System.out.println();

        String[] strArray = {"Java", "C++", "Python"};
        System.out.println("Truoc khi sap xep (String): " + Arrays.toString(strArray));
        ArrayUtils.sort(strArray);
        System.out.println("Sau khi sap xep: " + Arrays.toString(strArray));
        System.out.println();

        Student[] students = {
            new Student("Alice", 103),
            new Student("Bob", 101),
            new Student("Charlie", 102)
        };
        System.out.println("Truoc khi sap xep (Student): " + Arrays.toString(students));
        ArrayUtils.sort(students);
        System.out.println("Sau khi sap xep (theo id): " + Arrays.toString(students));
    }
}
