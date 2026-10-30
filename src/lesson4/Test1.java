package lesson4;

import java.util.Random;

public class Test1 {

    public static void main(String[] args) {
        Random random = new Random(); //генерирует рандомные числа в диапазоне от 0
        int a = random.nextInt();
        double b = random.nextDouble();
        int c = random.nextInt(100) + 1; // 1 означает что будут числа от 1 до 100 исключая 0. Правило: nextInt(N) генерирует числа от 0 до N-1


        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println();

        int[] numbers = new int[10];
//        заполняем массив рандомными данными
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(11);
            // выводим на печать
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // выводим на печать заполненый ранее данными массив
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

//      перебор с помощью цикла for, невозможно проводить динамическую инициализацию массива - только вывод
        for (int n : numbers) {
            System.out.print(n + " ");

        }
    }
}

