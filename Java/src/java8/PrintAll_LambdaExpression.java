package java8;

/*
Print all numbers using Lambda Expression

Input: 10, 20, 30, 40, 50

Expected output: 10 20 30 40 50
 */

import java.util.Arrays;
import java.util.List;

public class PrintAll_LambdaExpression {

    static void main() {

        List<Integer> number= Arrays.asList(10,20,30,40,50);

        number.forEach(x->{
            System.out.println(x);
        });

    }
}
