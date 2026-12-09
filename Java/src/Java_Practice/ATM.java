package Java_Practice;

public class ATM {

    static void main() {

        BankAccount objB= new BankAccount();

        objB.accountHolder="Poovarasan" ;
        objB.accountNumber=1208108031257L;
        objB.balance=1000F;
        objB.withdrawalAmount=500F;

        objB.withdrawMoney();
        String remaingBal=objB.getAccountStatus();

        System.out.println(remaingBal);


    }
}

class BankAccount {

    String accountHolder;
    long accountNumber;
    float balance;
    float withdrawalAmount;

    public void withdrawMoney() {

        //If withdrawal amount is greater than balance, print "Insufficient Balance".
        if(withdrawalAmount>balance) {
            System.out.println("Insufficient Balance");
        }

        //If withdrawal amount is less than or equal to zero, print "Invalid Amount"

        else if (withdrawalAmount<=0) {
            System.out.println("Invalid Amount");
        }
        //deduct the withdrawal amount and display the remaining balance
        else {

            balance=balance - withdrawalAmount ;
            System.out.println(balance);
        }
    }

    public String getAccountStatus() {

       return "accountHolder : "+accountHolder + "Remaining Balance : " + balance;
    }
}
