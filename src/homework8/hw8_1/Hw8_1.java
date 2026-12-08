package homework8.hw8_1;

public class Hw8_1 extends MethodMain {

    /*
    Задача 1: Ввести 3 строки с консоли, найти самую короткую и самую длинную строки. Вывести найденные строки и их длину.
     */
    public static void main(String[] args) {
        String s1 = addString("Введите первую строку: ");
        String s2 = addString("Введите вторую строку: ");
        String s3 = addString("Введите третью строку: ");

        String[] arr = {s1, s2, s3};
        String max = arr[0];
        String min = arr[0];
        for (String s : arr) {
            if (s.length() > max.length()) {
                max = s;
            }
            if (s.length() < min.length()) {
                min = s;
            }
        }
        System.out.println("самая длинная строка - ".concat(max).concat(" её длина - ").concat(String.valueOf(max.length())));
        System.out.println("самая короткая строка - ".concat(min).concat(" её длина - ").concat(String.valueOf(min.length())));

    }
}
