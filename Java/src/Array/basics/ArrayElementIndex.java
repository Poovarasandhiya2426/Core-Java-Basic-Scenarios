/*
10. Array Element Index
- Create an array containing 5 numbers.
- Print each element along with its index.
 */

package Array.basics;

public class ArrayElementIndex {

    static void main() {

        int[] num= {23,32,44,11,88};
        for(int i=0; i<num.length; i++) {
            System.out.println(("index of "+ i +" elements = "+ num[i] ));
        }

    }

}
