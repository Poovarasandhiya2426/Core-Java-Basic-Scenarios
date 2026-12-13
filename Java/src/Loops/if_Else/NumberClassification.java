package Loops.if_Else;

/*
Number Classification
- Print numbers from 1 to 100.
- If divisible by 2, print "Even".
- Otherwise, print "Odd".
- Additionally, if divisible by 5, print "Multiple of 5".
 */

public class NumberClassification {

    static void main() {

        for(int i=1; i<=100; i++) {
            if (i % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }


            if(i%5==0) {
                System.out.println("Multiple of 5");
            }

            System.out.println(i);
        }

    }
}
