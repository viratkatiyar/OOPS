package PassingArguments;

import java.lang.reflect.Array;
import java.util.ArrayList;

// that's why java is always pass by value
public class PassingObjectReference {
    static void main(String[] args) {
        ArrayList<Integer> myList = new ArrayList<>();
        myList.add(10);
        myList.add(20);
        System.out.println("Before : " + myList);
        change(myList);
        System.out.println("After : " + myList);
    }
    public static void change(ArrayList<Integer> List){ // or pass same name myList
        List = new ArrayList<>();
        List.add(3);
        List.add(5);
    }
}
