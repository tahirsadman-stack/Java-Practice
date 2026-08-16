class Manager extends Employee {
    private String department;
    private int employeeCount;

    // Constructors
    public Manager() {
        super();
    }

    public Manager(String name, double salary, String dept, int empCount) {
        super(name, salary);
        this.department = dept;
        this.employeeCount = empCount;
    }

    // Getters and Setters
    public String getDept() { return department; }
    public void setDept(String dept) { this.department = dept; }

    public int getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(int empCount) { this.employeeCount = empCount; }

    // Overridden Methods
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Employee Count: " + employeeCount);
    }

    @Override
    public double calculateBonus(double bonus) {
        double regularBonus = super.calculateBonus(bonus);
        return regularBonus + (500 * employeeCount);
    }
}