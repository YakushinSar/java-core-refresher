package homework5.hw5_2;

public class Main {

    public static void main(String[] args) {
        Bankomat b = new Bankomat(5, 5, 5);
        b.showBalance();
        b.replenishment(3, 3, 3);
        b.showBalance();
        System.out.println();
        b.withdrawal(370);
        b.showBalance();
    }
}
