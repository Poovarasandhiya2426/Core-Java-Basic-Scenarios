/*
19. Multiplication of Array Elements
- Store 5 numbers in an array.
- Multiply all elements and print the final result.
 */
package Array.ForLoop;

public class MultiplicatioArrayElements {

    static void main() {
        int[] num = {4,2,2,2,1};
        int multiply=1;

        for(int i=0; i<num.length; i++) {
            multiply=multiply*num[i];
        }
        System.out.println(multiply);
    }
}
