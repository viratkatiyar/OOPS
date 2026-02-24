package GetterAndSetter;

public class Product {
    private int id;
    private String name;
    private double price;
    public Product(int i, String n, double p){
        id = i;
        name = n;
        price = p;
    }
//    public void setId(int i){
//        if(i <= 0){
//            System.out.println("Id cant be neg");
//            return;
//        }
//        id = i;
//    }
//    public void setPrice(double p){
//        if (p < 0.0){
//            System.out.println("Price must be positive");
//            return;
//        }
//        price = p;
//    }
    public void setName(String s){
        name = s;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
}
