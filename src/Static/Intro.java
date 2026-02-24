package Static;
class Demo{
    int a;      // instance variables
    static int b; // java does not wait for object creation , create memory when class in use , if 0 object created still
    // 1 copy of b will created by java
}
public class Intro {
    static void main(String[] args) {
        Demo d1 = new Demo();
        Demo d2 = new Demo();
        Demo d3 = new Demo();
        d1.a = 10;
        d2.a = 20;
        d3.a = 30;
        System.out.println(d1.a + " " + d2.a + " " + d3.a);
        d1.b = 10;
        d2.b = 20;   // although it is not giving error but always
        // access static member through class only
        d3.b = 30;
        // like this
        Demo.b = 40;
        System.out.println(d1.b + " " + d2.b + " " + d3.b);
    }
}
