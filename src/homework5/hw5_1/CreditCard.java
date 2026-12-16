package homework5.hw5_1;

public class CreditCard {

    /*
Создать класс CreditCard c полями номер счета, текущая сумма на счету. Добавьте метод, который позволяет начислять сумму
 на кредитную карточку. Добавьте метод, который позволяет снимать с карточки некоторую сумму. Добавьте метод, который
  выводит текущую информацию о карточке. Напишите программу, которая создает три объекта класса CreditCard у которых заданы
   номер счета и начальная сумма. Тестовый сценарий для проверки: Положите деньги на первые две карточки и снимите с
   третьей. Выведите на экран текущее состояние всех трех карточек.
     */

    int accountNumber;
    int currentAccountBalance;

    public void addSumToCard(int sum) {
        currentAccountBalance += sum;
        System.out.println("Карта пополняется на сумму " + sum);
    }

    public void takeOffSumToCard(int sum) {
        if (currentAccountBalance < sum) {
            System.out.println("Недостаточно средств");
            return;
        }
        currentAccountBalance -= sum;
        System.out.println("С карты происходит списание суммы " + sum);
    }

    public void cardInfo() {
        System.out.println("На карте " + accountNumber + " текущий баланс составляет " + currentAccountBalance + " рублей");
    }

    public CreditCard(int accountNumber, int currentAccountBalance) {
        this.accountNumber = accountNumber;
        this.currentAccountBalance = currentAccountBalance;
    }
}
