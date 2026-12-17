/*
14. Lowest Product Price
- Store 6 product prices.
- Find the lowest price.
 */
package Array.ForLoop;

public class LowestProductPrice {
    static void main() {

        int[] price={3,4,5,6,7,2,4};

        int lowestPrice=price[0];

        for(int i=0; i<price.length; i++) {

            if(price[i]<lowestPrice) {
                lowestPrice=price[i];
            }
        }

        System.out.println("lowestPrice = "+lowestPrice);
    }


}
