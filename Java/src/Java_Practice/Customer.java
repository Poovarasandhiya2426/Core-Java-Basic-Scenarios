package Java_Practice;

public class Customer {

    static void main() {

        Shopping objC= new Shopping();

        objC.calculateDiscount(1000);

    }
}

class Shopping {

    double disCount;
    double bill;
    public void calculateDiscount( double amount) {
        if(amount >=5000) {
            disCount=amount*20/100;
        } else if (amount>=2000) {
            disCount=amount*10/100;
        }
        else {
            System.out.println(amount);
        }

        bill= amount-disCount;

        System.out.println("Original Amount = "+ amount);
        System.out.println(("Discount = "+ disCount));
        System.out.println(bill);
    }
}
