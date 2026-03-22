class Technician extends Employee{
    private int overtimeHours;
    private static final int OVERTIME_RATE = 20000;

    public Technician(String id, String name, double baseSalary, int overtimeHours) {
        super(id, name, baseSalary);
        this.overtimeHours = overtimeHours;
    }
    public double calculatePay() {
        return baseSalary + overtimeHours * OVERTIME_RATE;
    }
    public void work() {
        System.out.println("Lap dat thiet bi");
    }
}