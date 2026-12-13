package Loops;

//Print numbers between 1 and 100 that are divisible by both 3 and 5.
public class DivisibilityChecker {


    static void main() {

        for(int i=1; i<=100; i++) {

            if(i%3==0 && i%5==0) {
                System.out.println(i);
            }
        }
    }
}
