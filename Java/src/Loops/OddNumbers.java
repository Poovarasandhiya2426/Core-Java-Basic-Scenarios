package Loops;

public class OddNumbers {
    //Print all odd numbers from 1 to 50

    static void main() {

        for(int i=0; i<=50; i++) {
            if(i%2==1) {                              // if(i%2!=0)
                System.out.println(i);
            }
        }
    }
}
