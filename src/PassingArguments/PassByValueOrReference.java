package PassingArguments;

public class PassByValueOrReference {
    static void main(String[] args) {
        int x = 10, y = 20;
        System.out.println("Before Incrementing : x = " + x + " y = " + y);
        increment(x, y);
        System.out.println("After Incrementing : x = " + x + " y = " + y);
    }
    public static void increment(int a, int b){
        a = a + 5;
        b = b + 5;
    }
}
