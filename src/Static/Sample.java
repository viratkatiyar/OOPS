package Static;

public class Sample {
    int a = 10;

    static void main(String[] args) {
        Sample s = new Sample();
        System.out.println("a = " + s.a);
        // if we want to access a non-static variable from a static method , we need to create its object
    }
}
