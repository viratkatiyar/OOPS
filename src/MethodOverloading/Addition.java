package MethodOverloading;

public class Addition {
    public int add(int a, int b){
        return a + b;
    }
    public int add(int a, int b, int c){
        return a + b + c;
    }                                                // method overloading
    public int add(int a, int b, int c, int d){
        return a + b + c + d;
    }
    public double add(double a, double b){
        return a + b;
    }
    public String add(String s1, String s2){
        return s1 + s2;
    }
    public void show(int age, String name){
        System.out.println("age = " + age);
        System.out.println("name = " + name);
    }
    public void show(String name, int age){
        System.out.println("name = " + name);
        System.out.println("age = " + age);
    }
}
