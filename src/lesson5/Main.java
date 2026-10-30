package lesson5;

public class Main {

    public static void main(String[] args) {
        countSong(1, 4, 6, 6);
        System.out.println();
        countSong(3, 5);
        System.out.println();
        countSong(1);
        System.out.println();
    }


    public static void countSong(int... numbers) {
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }
}

