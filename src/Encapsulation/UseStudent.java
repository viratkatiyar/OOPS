package Encapsulation;

public class UseStudent {
    public static void main(String[] args) {
        Student s;
        s = new Student();
        s.setStudent(101, "Amit", 82.9); // setter
        s.showStudent(); // getter

        Student p;
        p = new Student();
        p.setStudent(102, "Sumit", 65.3);
        p.showStudent();
    }
}
