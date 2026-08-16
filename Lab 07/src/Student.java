class Student {
    private String name;
    private String ID;
    private double GPA;

    public Student() {
        this.name = "Unknown";
        this.ID = "0000";
        this.GPA = 0.0;
    }

    public Student(String name, String ID, double GPA) {
        this.name = name;
        this.ID = ID;
        this.GPA = GPA;
    }

    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    public void displayStudentInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + ID);
        System.out.println("Student CGPA: " + GPA);
    }
}

