/*
18. Count Positive and Negative Values
- Store 10 positive and negative numbers.
- Count positive, negative and zero values separately.
 */
package Array.ForLoop;

public class CountPositiveNegativeValues {

    static void main() {

        int[] num = {45, -65, 43, -20, 45, 34, 70, -99, -31, 30,0};


        int positiveCount=0;
        int negativeCount=0;

        int zeroValues=0;

        for(int i=0; i<num.length; i++) {

            if(num[i]>0) {
                positiveCount++;
            } else if (num[i]<0) {
                negativeCount++;

            }
            else {
                zeroValues++ ;
            }
        }

        System.out.println("Positive values : " +positiveCount);
        System.out.println("Negative values : " +negativeCount);
        System.out.println("Zero values : " +zeroValues);
    }
}
