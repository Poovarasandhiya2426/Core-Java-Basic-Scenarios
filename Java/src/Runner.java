
public class Runner {

    public static void main(String[] args) {

        // Create ActionPrinter object
        ActionPrinter obj = new ActionPrinter();

        // Call void method directly
        obj.printLine();

        // Call return method and store the result
        String message = obj.getLine();

        // Print returned String
        System.out.println(message);
    }
}


class ActionPrinter {

    // Void method - prints directly
    public void printLine() {
        System.out.println("This is a void method.");
    }

    // Return method - returns a String
    public String getLine() {
        return "This is a return method.";
    }
}

