package homework4;

import java.util.Random;
import java.util.Scanner;

public class Hw4_1 {

    /*
    Задача 1: Пройти по массиву, вывести все элементы в прямом и в обратном порядке.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Введите размер массива: ");
        int size = sc.nextInt();

        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(100) + 1;// Заполняем числами от 1 до 100

        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");

        }
        System.out.println();

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
    }
}
