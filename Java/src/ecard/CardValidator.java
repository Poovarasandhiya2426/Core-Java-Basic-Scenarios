package ecard;

public class CardValidator {


    //Checking sender name.

    public void checkSenderName(String senderName) {

        if (senderName == null || senderName.trim().isEmpty()) {
            throw new InvalidCardException("Sender Name cant be empty");
        }
    }

    //Checking receiver name.

    public void checkReceiverName(String receiverName) {
        if (receiverName == null || receiverName.trim().isEmpty()) {
            throw new InvalidCardException("Receiver Name cant be empty");
        }
    }

    //Checking message.

    public void checkMessage(String msg) {
        if (msg == null || msg.isEmpty()) {
            throw new InvalidCardException("Message Name cant be empty");
        }
    }

    //Validating card type.
    public void checkCardType(String cardType) {

        if (cardType == null || cardType.trim().isEmpty()) {
            throw new InvalidCardException("Card type cannot be empty");
        }

        if (!cardType.equalsIgnoreCase("Birthday") &&
                !cardType.equalsIgnoreCase("Wedding") &&
                !cardType.equalsIgnoreCase("Anniversary") &&
                !cardType.equalsIgnoreCase("Festival")) {

            throw new InvalidCardException("Invalid card type: " + cardType);
        }
    }


    // Checking all card details

    public void checkCardDetails(String senderName, String receiverName,
                                 String msg, String cardType) {

        checkSenderName(senderName);
        checkReceiverName(receiverName);
        checkMessage(msg);
        checkCardType(cardType);




    }





}
