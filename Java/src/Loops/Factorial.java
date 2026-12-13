package Loops;

public class Factorial {
    //Calculate the factorial of a given number  Example: 5! = 120.



    static void main() {
        int fac=1;
        for(int i=1; i<=5; i++) {

            fac=fac*i;
        }

        System.out.println(fac);
    }
}
