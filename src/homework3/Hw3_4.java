package homework3;

public class Hw3_4 {

    /*Задача 4: Необходимо, чтоб программа выводила на экран вот такую последовательность: 7 14 21 28 35 42 49 56 63 70 77 84 91 98.
     В решении используйте цикл while.
         */
    public static void main(String[] args) {
        for (int i = 7; i <= 98; i += 7) {
            System.out.print(i + " ");
        }

        System.out.println();

        int number = 7;
        while (number <= 98) {
            System.out.print(number + " ");
            number += 7;
        }
    }
}
