
public class Caller {

    public static void main(String[] args) {

        // Create ValueProvider object
        ValueProvider obj = new ValueProvider();

        // Call return method and store the value
        String message = obj.giveMessage();

        // Print the returned message
        System.out.println(message);
    }


}


 class ValueProvider {

    public String giveMessage() {

        return "Hello from return";

    }
}

