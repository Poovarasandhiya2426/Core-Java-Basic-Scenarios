/*
4. Update Product Price
- Create an array containing 5 product prices.
- Update the third product price.
- Print the updated array
 */
package Array.basics;

import java.util.Scanner;

public class UpdateProductPrice {

    static void main() {
        Scanner sc = new Scanner(System.in);

        String[] productName={"pencil","pen","eraser","stabler","note"} ;

        int[] price= new int[5];

        for(int i=0; i<productName.length; i++) {

            System.out.println("Enter "+ productName[i]+ " price : ");
            price[i]=sc.nextInt();
        }

        price[2]= price[2] +2;
        // Display and Update the third product price.

        for(int i=0; i<price.length; i++) {


            System.out.println(productName[i]+" price : "+ price[i]);
        }

    }
}
