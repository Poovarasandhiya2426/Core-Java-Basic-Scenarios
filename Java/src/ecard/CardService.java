
package ecard;

public class CardService {

    // Creating cards
    public ECard createCard(int cardId, String senderName,
                            String cardType, String receiverName,
                            String message, double price, boolean sent) {

        return new ECard(
                cardId,
                senderName,
                receiverName,
                cardType,
                message,
                price,
                false
        );
    }

    // Displaying card information
    public void displayCardInfo(ECard card) {

        card.displayCardDetails();
    }

    // Sending cards
    public void sendCards(ECard send) {

        send.setSent(true);

        System.out.println("E-Card sent successfully!");
    }

    // Calculating prices
    public double calculatePrice(ECard card) {

        double finalPrice = card.getPrice();

        return finalPrice;
    }
}
