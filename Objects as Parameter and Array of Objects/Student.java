public class Student {
    
    // Name, id and cgpa

    public String name;
    public int id;
    private double cgpa;

    public Student(String name, int id, double cgpa){
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    public double getCgpa(){
        return this.cgpa;
    }

    public void setCgpa(double cgpa){
        this.cgpa = cgpa;
    }

    public void displayInfo(){
        System.out.println("Name: "+this.name+" ID: "+this.id+" CGPA: "+this.cgpa);
    }

    // A method can take objects as parameter
    // A method that can compare two student objects

    public void compareStudents(Student s){
        if(this.cgpa>=s.cgpa){
            System.out.println(this.name+" has higher cgpa than "+s.name);
        }else{
            System.out.println(this.name+" has lower cgpa than "+s.name);
        }
    }
}
