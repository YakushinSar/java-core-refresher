package homework5.hw5_1;

public class Main {

    public static void main(String[] args) {
        CreditCard card1 = new CreditCard(11111, 100);
        CreditCard card2 = new CreditCard(22222, 200);
        CreditCard card3 = new CreditCard(33333, 300);
        CreditCard card4 = new CreditCard(44444, 200);

        card1.addSumToCard(100);
        card2.addSumToCard(200);

        card3.takeOffSumToCard(300);
        card4.takeOffSumToCard(400);
        System.out.println();

        card1.cardInfo();
        card2.cardInfo();
        card3.cardInfo();
        card4.cardInfo();
    }
}
