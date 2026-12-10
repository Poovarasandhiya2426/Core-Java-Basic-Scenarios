package Java_Practice;

public class ATM2 {

    static void main() {

        Bank2 objB= new Bank2();
        objB.balance=50000;
        objB.checkWithdrawlMoney(890000);

    }
}
class Bank2 {

    double balance;

    void checkWithdrawlMoney(double amount) {
        if(amount<=0) {
            System.out.println(("Invalid Amount"));
        } else if (amount>=balance) {
            System.out.println("Insufficient balance");
        }
        else  {
            balance=balance-amount;
            System.out.println(balance);
        }
    }
}
