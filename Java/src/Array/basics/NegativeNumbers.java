/*
8. Negative Numbers
- Create an integer array containing positive and negative numbers.
- Print only negative numbers.
 */

package Array.basics;


public class NegativeNumbers {

    static void main() {

        int[] num={-2,3,21,2,-4,-93,-21};

        System.out.print("Negative Number : ");
        for(int i=0; i<num.length; i++) {
            if(num[i]<0) {
                System.out.println(num[i]);
            }
        }
    }
}