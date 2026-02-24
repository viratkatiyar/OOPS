package Static;
class MyMath{
    public static int add(int a, int b){
        return a + b;
    }
}
public class UseMyMath {
    static void main(String[] args) {
        System.out.println("Sum of 10 and 20 : " + MyMath.add(10, 20));
    }
}
