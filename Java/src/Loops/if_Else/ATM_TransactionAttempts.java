package Loops.if_Else;

public class ATM_TransactionAttempts {
    static void main() {

        int balance=10000;
        int withdrawalAmount = 0;

        for(int i=1; i<=3; i++) {
            if (i == 1) {
                withdrawalAmount = 12000;
            }
            else if (i == 2) {
                withdrawalAmount = 0;
            }
            else {
                withdrawalAmount = 3000;
            }

            System.out.println("Attempt: " + i);
            System.out.println("Withdrawal Amount: " + withdrawalAmount);

            if(withdrawalAmount<=0) {
                System.out.println("Invalid Amount");
            } else if (withdrawalAmount>balance) {
                System.out.println("Insufficient Balance");
                
            }

            else {
                balance=balance-withdrawalAmount ;
                System.out.println("Remaining Balance" + balance);
            }

        }

    }
}
