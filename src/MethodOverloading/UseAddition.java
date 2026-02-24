package MethodOverloading;

public class UseAddition {
    static void main(String[] args) {
        Addition obj = new Addition();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(2.24, 20.6));
        System.out.println(obj.add("Good", "Morning"));
        System.out.println(obj.add(10, 20, 30, 40));
        System.out.println(obj.add(10, 20, 30));


        obj.show(21, "Sumit");
        obj.show(22, "Aman");
    }
}
