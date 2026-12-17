/*
16. Sum of Even Numbers
- Store 10 numbers in an array.
- Calculate the sum of even numbers only.
 */

package Array.ForLoop;

public class SumEvenNumbers {

    static void main() {

        int[] num = {45, 65, 43, 20, 45, 34, 70, 99, 31, 30};

        int sum=0;

        for(int i=0 ; i<num.length; i++) {
            if(num[i]%2==0) {
                sum=sum+num[i];
            }
        }

        System.out.println(sum);
    }
}
