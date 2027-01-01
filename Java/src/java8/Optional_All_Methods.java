package java8;

import java.util.Optional;

public class Optional_All_Methods {
    static void main() {

        // 1. of()
        Optional<String> name = Optional.of("Arun");
        System.out.println("of(): " + name);

        // 2. get()
        System.out.println("get(): " + name.get());

        // 3. isPresent()
        System.out.println("isPresent(): " + name.isPresent());

        // 4. isEmpty()
        System.out.println("isEmpty(): " + name.isEmpty());

        // 5. empty()
        Optional<String> emptyName = Optional.empty();
        System.out.println("empty(): " + emptyName);

        // 6. ofNullable()
        String employeeName=null;
        Optional<String> nullableName=Optional.ofNullable(employeeName);
        System.out.println("ofNullable(): " + nullableName);

        // 7. orElse()
        System.out.println("orElse(): " + nullableName.orElse("Default value"));

        // 8. orElseThrow()

        try {
            System.out.println(nullableName.orElseThrow(()->
                    new RuntimeException("Enployee not found")));
        }
        catch (RuntimeException e) {
            System.out.println("orElseThrow(): "+ e.getMessage());
        }
    }
}
