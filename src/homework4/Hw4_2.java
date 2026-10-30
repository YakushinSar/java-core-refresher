package homework4;

import java.util.Random;
import java.util.Scanner;

public class Hw4_2 {

    /*Задача 2:
Найти минимальный - максимальный элементы и вывести в консоль.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("введите размер массива числом: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(100) + 1;// Заполняем числами от 1 до 100
            System.out.print(arr[i] + " ");

        }
        int min = arr[0];
        int max = arr[0];
        for (int a : arr) {
            if (a < min) {
                min = a;
            }
            if (a > max) {
                max = a;
            }
        }
        System.out.println();

        System.out.println("min = " + min);
        System.out.println("max = " + max);
    }
}
