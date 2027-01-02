package java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamAPI_All_Methods {

    static void main() {

        List<Integer> number= Arrays.asList(10, 20, 30, 40, 50, 20, 30);

        // 1. filter() - Filter numbers greater than 20

        List<Integer> a= number.stream()
                .filter(x->x>20)
                        .toList();

        System.out.println("filter(): " + a);

        // 2. map() - Multiply each number by 2

        List<Integer> b= number.stream()
                .map(x->x*2)
                .toList();
        System.out.println("map(): " + b);

        // 3. distinct() - Remove duplicate numbers
        List<Integer> c= number.stream()
                .distinct()
                .toList();

        System.out.println("distinct(): " + c);

        // 4. sorted() - Ascending order
        List<Integer> d= number.stream()
                .sorted().toList();
        System.out.println("sorted(): " + d);

        // 5. sorted(Comparator.reverseOrder()) - Descending order

        List<Integer> e= number.stream()
                .sorted(Comparator.reverseOrder()).toList();
        System.out.println("Descending: " + e);

        // 6. limit() - Get first 3 elements

        List<Integer> f= number.stream()
                .limit(3).toList();
        System.out.println("limit(): " + f);


        // 7. skip() - Skip first 2 elements
        List<Integer> g= number.stream()
                .skip(2).toList();
        System.out.println("skip(): " + g);

        // 8. count() - Count total elements

        long i= number.stream()
                .count();

        System.out.println("count(): " + i);

        // 9. min() - Find minimum number

        Integer min= number.stream()
                .min(Integer::compareTo).get();
        System.out.println("min()(): " + min);

        // 10. max() - Find maximum number

        Integer max= number.stream()
                .max(Integer::compareTo).get();
        System.out.println("max(): " + max);

        // 11. forEach() - Print each element
        System.out.print("forEach(): ");

        number.stream()
                .forEach(x->{
                    System.out.print(x+ " ");
                });

        // 12. reduce() - Calculate sum

        Integer sum= number.stream()
                .reduce(0, (y, z) -> y + z);
        System.out.println("reduce(): " + sum);

        // 13. anyMatch() - Any number greater than 40?

        boolean anyMatch= number.stream()
                .anyMatch(x->x>40);
        System.out.println("anyMatch(): " + anyMatch);

        // 14. allMatch() - All numbers greater than 15

        boolean allMatch= number.stream()
                .allMatch(x->x>15);
        System.out.println("allMatch(): " + allMatch);

        // 15. noneMatch() - No negative numbers?

        boolean noneMatch= number.stream()
                .noneMatch(x->x<0);
        System.out.println("noneMatch(): " + noneMatch);

        // 16. findFirst() - Find first element

        Integer findFirst= number.stream()
                .findFirst().get();
        System.out.println("findFirst(): " + findFirst);

        // 17. findAny() - Find any element
        Integer findAny= number.stream()
                .findAny().get();
        System.out.println("findAny(): " + findAny);

        // 18. toArray() - Convert List into Array

        Object[] array=number.stream()
                .toArray();
        System.out.println("toArray(): " + Arrays.toString(array));


        // 19. peek() - Inspect elements during processing
        List<Integer> peek= number.stream()
                .peek(x->
                    System.out.println("Processing Elements(Peek method "+ x)).toList();

        System.out.println("peek(): " + peek);

        // 20. flatMap() - Flatten nested Lists

        List<List<Integer>> nestedList=Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6) );

        List<Integer> flatMap= nestedList.stream()
                .flatMap(x->x.stream()).
                toList();
        System.out.println("flatMap(): " + flatMap);

        // 21. stream() - Convert collection into Stream

        number.stream().forEach(x->System.out.println(x));

        // 22. collect() - Collect elements into Set

        Set<Integer> collect= number.stream().collect(Collectors.toSet());
        System.out.println("collect(): " + collect);


        // 23. mapToInt() - Convert to IntStream and calculate sum

        int total=number.stream()
                .mapToInt(Integer::intValue).sum();
        System.out.println("mapToInt().sum(): " + total);








    }
}
