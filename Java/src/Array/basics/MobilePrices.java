/*
3. Mobile Prices
- Create an array to store 6 mobile phone prices.
- Print the first, third and last element.
 */
package Array.basics;

import java.util.Scanner;

public class MobilePrices {

    static void main() {

        Scanner sc= new Scanner(System.in) ;

        String[] mobiles= {"vivo", "oppo", "apple", "redmi", "moto"} ;

        double[] price= new double[5];

        //get mobile price from user

        for(int i=0; i<mobiles.length; i++) {
            System.out.println("Enter "+ mobiles[i] + " price : ");

            price[i]=sc.nextDouble();
        }

        //display mobile price

        for(int i=0; i<price.length; i++) {
            System.out.println(mobiles[i]+" = " +price[i]);
        }
        sc.close();

    }
}
