package Java_Practice;

public class Atm1 {
    static void main() {

        BankAccount1 objB= new BankAccount1();

        objB.name="Poovu";
        objB.balance=7000;
        objB.checkBalance();
        System.out.println(objB.getBalance());

    }
}

class BankAccount1 {

    String name;
    float balance;

    public void checkBalance() {
        if(balance >= 1000) {
            System.out.println("Sufficient Balance");
        }
        else {
            System.out.println("Low Balance");
        }
    }

    public float getBalance(){
        return balance;
    }
}
