package Static;
class Emp{
    private int age;
    private String name;
    private static String company = "Amazon";
    public Emp(int a, String n){
        age = a;
        name = n;
    }
    public void display(){
        System.out.println("age : " + age + " name : " + name + " company : " + company);
    }
    public static void showCompany(){
        System.out.println("Company name : " + company);
    }
    // since company is same for all employees why we waste memory ex ;  when 100 object is created 100
    // company variables are created ,  so to share this common thing between all we make this as static variable
}
public class StaticDemo {
    static void main(String[] args) {
        Emp.showCompany();
        Emp e = new Emp(20, "Virat");
        Emp f = new Emp(30, "Akash");
        Emp g = new Emp(25, "Don");
        e.display();
        f.display();
        g.display();
    }
}
