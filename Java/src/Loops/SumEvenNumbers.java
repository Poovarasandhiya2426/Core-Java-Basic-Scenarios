package Loops;

//Calculate the sum of even numbers from 1 to 50.
public class SumEvenNumbers {

    static void main() {

        int total=0;
        for(int i=1; i<=50; i++) {
            if(i%2==0) {
                total=total+i;

            }
        }
        System.out.println(total);
    }
}
