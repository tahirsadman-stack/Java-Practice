public class Main {
    
    public static void main(String[] args) {
        Student s1 = new Student("Alice",1,3.52);
        s1.displayInfo();

        Student s2 = new Student("Bob", 2, 2.55);

        s1.compareStudents(s2);
        s1.setCgpa(2.32);
        s2.compareStudents(s1);

        // int[] array1 = new int[7];

        Student[] studentArray = new Student[10];

        studentArray[0] = s1;
        studentArray[1] = s2;

        for(int i=2;i<studentArray.length;i++){
            studentArray[i] = new Student(RandomDataGenerator.generateRandomName(), i, RandomDataGenerator.generateRandomCGPA());
        }

        for(int i=0;i<studentArray.length;i++){
            studentArray[i].displayInfo();
        }

    }
}
