package ecard;

public class CardValidator {


    //Checking sender name.

    public void checkSenderName(String senderName) throws InvalidCardException {

        if (senderName == null || senderName.trim().isEmpty()) {
            throw new InvalidCardException("Sender Name cant be empty");
        }
    }

    //Checking receiver name.

    public void checkReceiverName(String receiverName) throws InvalidCardException  {
        if (receiverName == null || receiverName.trim().isEmpty()) {
            throw new InvalidCardException("Receiver Name cant be empty");
        }
    }

    //Checking message.

    public void checkMessage(String msg) throws InvalidCardException  {
        if (msg == null || msg.trim().isEmpty()) {
            throw new InvalidCardException("Message Name cant be empty");
        }
    }

    //Validating card type.
    public void checkCardType(String cardType) throws InvalidCardException  {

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
                                 String msg, String cardType)
            throws InvalidCardException {

        checkSenderName(senderName);
        checkReceiverName(receiverName);
        checkMessage(msg);
        checkCardType(cardType);
    }




    }


