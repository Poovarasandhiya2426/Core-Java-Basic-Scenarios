# Core Java – Basic Practice Scenarios

## Scenario 1: Return Method – Value Provider

**Difficulty:** Beginner

Create two classes:

**1. ValueProvider**
- Create a return method `giveMessage()` that returns a String.
- Example: `"Hello from return"`.

**2. Caller**
- Contains the `main()` method.
- Create an object for the `ValueProvider` class.
- Call the `giveMessage()` method.
- Store the returned value in a String variable.
- Print that variable.

---

## Scenario 2: Void Method vs Return Method

**Difficulty:** Beginner

Create two classes:

**1. ActionPrinter**

Create two methods:
- `printLine()` – A void method that prints a message directly and returns nothing.
- `getLine()` – A return method that returns a String message.

**2. Runner**
- Contains the `main()` method.
- Create an object for the `ActionPrinter` class.
- Call `printLine()` directly without storing anything.
- Call `getLine()` and capture its returned String.
- Print the returned String from Runner.
