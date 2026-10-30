package homework3;

import java.util.Scanner;

public class Hw3_5 {

    /*Задача *: Напишите программу, где пользователь вводит любое целое положительное число.
А программа суммирует все числа от 1 до введенного пользователем числа. Для ввода числа воспользуйтесь классом Scanner.
 Сделать проверку, чтобы пользователь не мог ввести некорректные данные
      */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("введите положительное число");
            return;
        }

        int summa = 0;
        int i = 1;
        while (i <= number) {
            summa += i;
            i++;
        }
        System.out.println("Сумма чисел от 1 до " + number + " = " + summa);
    }
}

