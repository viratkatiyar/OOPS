package Static.Block;

import Constructor.Account;

public class UseAccount {
    static void main(String[] args) {
        Account obj1 = new Account(101, "Amit", 50000);
        obj1.showAccount();

        Account obj2 = new Account(202, "Ashish", 876.098);
        obj2.showAccount();
    }
}
