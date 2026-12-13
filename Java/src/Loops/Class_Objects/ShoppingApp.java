/*
Shopping Discount for Multiple Customers

Create two classes:

Shopping
- Create a return method calculateDiscount(double amount).
- Amount greater than or equal to ₹5000: 20%.
- Amount greater than or equal to ₹2000: 10%.
- Otherwise: No discount.
- Return discount amount.
ShoppingApp
- Use a for loop to process 5 customers.
- Pass each customer's purchase amount.
- Display discount and final amount.
 */

package Loops.Class_Objects;

import Java_Practice.Customer;

public class ShoppingApp {

    static void main() {

        Shopping ObjS= new Shopping();

        for(int i=1; i<=5; i++) {

            double purchaseAmount=0;
            if(i==1) {
                purchaseAmount=2000;
            } else if (i==2) {
                purchaseAmount=1000;

            } else if (i==3) {
                purchaseAmount=6000;
            } else if (i==4) {
                purchaseAmount=400;
            }
            else {
                purchaseAmount=4500;
            }

            double discount=ObjS.calculateDiscount(purchaseAmount);
            double finalAmount=purchaseAmount - discount;

            System.out.println("Customer ID = " + i);
            System.out.println("PurchaseAmount = " + purchaseAmount);
            System.out.println("Discount = " + discount);
            System.out.println("FinalBill = " + finalAmount);

        }

    }
}

class  Shopping {

    double calculateDiscount(double amount) {

        if(amount>=5000) {
            return amount=amount*20/100;
        } else if (amount>=2000) {
            return amount=amount*10/100;
            
        }
        else {
            return 0;
        }

    }
}
