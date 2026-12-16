/*
6. Find Array Length
- Create an array containing 8 numbers.
- Print the total number of elements using .length.
 */

package Array.basics;

public class FindArrayLength {

    static void main() {

        int[] num={9,3,4,1,4,5,7,8};
        int count=0;
        for(int i=0; i<num.length; i++) {

            count=count+1;

        }

        System.out.println(count);

    }
}
