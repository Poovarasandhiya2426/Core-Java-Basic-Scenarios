package ecard;

public class CardService {

    //Creating cards.
    public ECard createCard(int cardId, String senderName,
                            String cardType, String receiverName,
                            String message, double price, boolean sent) {


        return new ECard(cardId,
                senderName,
                receiverName,
                cardType,
                message,
                price,
                false);


    }

    //Displaying card information.

    public void displayCardInfo(ECard card) {

        card.CardDetails();
    }

    //Sending cards

    public void sendCards(ECard send) {
        send.setSent(true);
        System.out.println("Ecard send information successfully");
    }

    //Calculating prices
    public double CalculatePrice(ECard price) {

        double finalPrice = price.getPrice();

        return finalPrice;

    }
}
