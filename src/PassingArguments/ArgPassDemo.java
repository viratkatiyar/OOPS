package PassingArguments;
class MyMath{
    public void add(int a, int b){   // a and b are formal arguments or parameters
        System.out.println("Sum : " + (a + b));
    }
}
public class ArgPassDemo {
    static void main(String[] args) {
        MyMath m = new MyMath();
        int x = 10, y = 20;
        m.add(x, y); // x and y are arguments (actual arguments or simply arguments)
    }
}
