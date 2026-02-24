package GetterAndSetter;

public class UseProduct {
    static void main(String[] args) {
        Product p1 = new Product(101, "Maggi", 35);
//        p1.id = - 100;
//        p1.price = - 1000; // no encapsulation , worst

//        p1.setId(-101);
//        p1.setPrice(35.0);
        System.out.println("product id = " + p1.getId());
        System.out.println("product name = " + p1.getName());
        System.out.println("product price = " + p1.getPrice());
        p1.setName("Atta Maggi");
        System.out.println("After Product change name ..  ");
        System.out.println("product id = " + p1.getId());
        System.out.println("product name = " + p1.getName());
        System.out.println("product price = " + p1.getPrice());
    }
}
