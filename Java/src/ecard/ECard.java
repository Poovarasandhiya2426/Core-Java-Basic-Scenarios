package ecard;

public class ECard {

    private int cardId;
    private String senderName;
    private String receiverName;
    private String cardType;
    private String message;
    private double price;
    private boolean sent;

    ECard(int cardId, String senderName, String cardType, String receiverName, String message, double price, boolean sent) {

        this.cardId=cardId;
        this.senderName=senderName;
        this.cardType=cardType;
        this.receiverName=receiverName;
        this.message=message;
        this.price=price;
        this.sent=sent;


    }


    public String getMessage() {
        return message;
    }

    public int getCardId() {
        return cardId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getCardType() {
        return cardType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isSent() {
        return sent;
    }

    public  void CardDetails() {

        System.out.println("========== E-CARD DETAILS ==========");
        System.out.println("Card ID       : " + cardId);
        System.out.println("Sender Name   : " + senderName);
        System.out.println("Receiver Name : " + receiverName);
        System.out.println("Card Type     : " + cardType);
        System.out.println("Message       : " + message);
        System.out.println("Price         : " + price);
        System.out.println("Sent Status   : " + sent);
        System.out.println("====================================");
    }





}
