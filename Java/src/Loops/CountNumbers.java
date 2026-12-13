package Loops;

//Count how many numbers are divisible by 5 between 1 and 100
public class CountNumbers {

    static void main() {

        int count=0;

        for(int i=1; i<=100; i++) {
            if(i%5==0) {
                count=count+1;
            }
        }

        System.out.println(count);
    }
}
