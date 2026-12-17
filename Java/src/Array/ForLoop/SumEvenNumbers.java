/*
16. Sum of Even Numbers
- Store 10 numbers in an array.
- Calculate the sum of even numbers and odd numbers.
 */

package Array.ForLoop;

public class SumEvenNumbers {

    static void main() {

        int[] num = {45, 65, 43, 20, 45, 34, 70, 99, 31, 30};

        int sumEven=0;
        int sumOdd=0;

        for(int i=0 ; i<num.length; i++) {
            if(num[i]%2==0) {
                sumEven=sumEven+num[i];
            }
            else {
                sumOdd=sumOdd+num[i];
            }
        }

        System.out.println("Sum of Even : "  + sumEven);
        System.out.println("Sum of Odd : "+ sumOdd);
    }
}
