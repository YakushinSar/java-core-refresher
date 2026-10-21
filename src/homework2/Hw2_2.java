package homework2;

public class Hw2_2 {

    /*
    Задача 2: В переменной n хранится двузначное число. Создайте программу, вычисляющую и выводящую на экран сумму цифр
     n. Например: n = 26, в результате мы должны получить 8 (2 + 6).
     */

    public static void main(String[] args) {
        int a = 26;
        int b = a / 10;
        int c = a % 10;
        System.out.println(b + c);
    }
}
