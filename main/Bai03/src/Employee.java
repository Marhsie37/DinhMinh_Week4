abstract class Employee implements IWorkable{
    public String id;
    public String name;
    public double baseSalary;
    public Employee(String id, String name, double baseSalary){
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public abstract double calculatePay();
    public String getName(){
        return name;
    }
    //employee ko can implement ham work cua interface do employee la abstract class 
}