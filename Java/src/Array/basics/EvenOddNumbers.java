
/*
9. Even and Odd Numbers
- Create an array containing 10 numbers.
- Print even and odd numbers separately using if-else.
 */
package Array.basics;

public class EvenOddNumbers {

    static void main() {

        String evenNumbers = "";
        String oddNumbers = "";


        int[] num={1,2,3,4,5,6,7,8,9,10};

        for(int i=0 ; i<num.length; i++) {

            if(num[i]%2==0) {
                evenNumbers=evenNumbers+num[i] +", ";
            }
            else {
                oddNumbers=oddNumbers+num[i]+", ";
            }

        }

        System.out.println("Even Numbers: " + evenNumbers);
        System.out.println("Odd Numbers: " + oddNumbers);
    }
}
