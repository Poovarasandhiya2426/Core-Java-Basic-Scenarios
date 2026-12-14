
/*
Scenario 1: Login Attempt System

Create a program using while loop.
- Declare a variable attempt = 1.
- Allow the user 3 login attempts.
- Print "Login Attempt 1", "Login Attempt 2", etc.
- Stop after 3 attempts.
 */
package Loops.while_loop;

public class LoginAttemps {

    static void main() {

        int attempt=1;

        while(attempt<=3) {
            System.out.println("attempt = " +attempt);
            attempt++;
        }
        System.out.println("maximum time attemt reached");
    }
}
