/*
5. Reverse Display
- Create an array containing 10 numbers.
- Print the elements from last index to first index.
- Don't modify the original array.
 */
package Array.basics;

public class ReverseDisplay {

    static void main() {

        int[] number= {1,2,3,4,5,6,7,8,9,10} ;

        for(int i=number.length-1; i>=0; i--) {

            System.out.println(number[i]);
        }
    }
}
