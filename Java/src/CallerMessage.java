public class CallerMessage {

    public static void main() {
        MessageProvider objCMsgProvider= new MessageProvider() ;

        String store=objCMsgProvider.giveMessage();
        System.out.println(store);

    }
}

class MessageProvider {

    public String giveMessage() {
        return "welcome to java programming" ;
    }

}
