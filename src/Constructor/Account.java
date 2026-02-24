package Constructor;

public class Account {
    private int accountId;
    private String name;
    private double balance;
    public Account(int id, String n, double bal){ // parameterized constructor
        accountId = id;
        name = n;
        balance = bal;
        System.out.println("Constructor called .. ");
    }
    public void showAccount(){
        System.out.println("id = " + accountId);
        System.out.println("name = " + name);
        System.out.println("balance = " + balance);
    }
}
