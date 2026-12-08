package lesson7;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /*
        try {
            //код который приводит к исключению
        } catch (тип исключения к которому может привести код) {
            //код который надо выполнить в случае того если мы поймали исключение
        }
         */
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Введите число: ");
            int num = scanner.nextInt();
            System.out.println("Вы ввели число: " + num);
        } catch (Exception e) {
            System.out.println("Введено некорректное значение " + e.getStackTrace());
        }
        System.out.println("Программа все равно продолжила работать");
    }

    /*
    Scanner scanner = new Scanner(System.in);
     try {
        int[] num = {1, 2, 3};
        System.out.println(num[10]);
    } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) { // тут ексепшены в логическом операторе или
        System.out.println("Произошла типовая ошибка");
    }
System.out.println("Программа все равно продолжила работать");
     */
}