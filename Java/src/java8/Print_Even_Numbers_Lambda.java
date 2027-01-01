package java8;

/*
Print only even numbers using Lambda

Input: 1, 2, 3, 4, 5, 6

Expected output: 2 4 6
 */

import java.util.Arrays;
import java.util.List;

public class Print_Even_Numbers_Lambda {

    static void main() {

        List<Integer> number= Arrays.asList( 1, 2, 3, 4, 5, 6);

        number.forEach(x->{
            if(x%2==0) {
                System.out.println(x);
            }
        });

    }
}
