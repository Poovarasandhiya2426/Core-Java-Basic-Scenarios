package java8;

import java.util.Arrays;
import java.util.List;

public class StreamAPI_All_Methods {

    static void main() {

        List<Integer> number= Arrays.asList(10, 20, 30, 40, 50, 20, 30);

        // 1. filter() - Filter numbers greater than 20

        List<Integer> a= number.stream()
                .filter(x->x>20)
                .toList();

        System.out.println("filter(): " + a);



    }
}
