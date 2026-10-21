package homework2;

public class Hw2_4 {

    /*
    //Задача 4: В переменной n хранится вещественное число с ненулевой дробной частью. Создайте программу, которая
    округляет число n до ближайшего целого и выводящую результат на экран.
     */

    public static void main(String[] args) {
        double n = 10.11;
        int result = (int) (n + 0.5);
        System.out.println(result);
    }
}
