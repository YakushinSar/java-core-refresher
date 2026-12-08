package lesson8;

public class Main {

    public static void main(String[] args) {
        //1 это ссылка на один объект
        String text = "Hello";
        //2 это ссылка на другой объект, новый, хоть и название одинаковое text.
        text = text + " Java";
        System.out.println(text);

        //3 создатся новый объект всегда через new
        String text1 = new String("Hello");
        //4 создание строки из массива символов
        char[] letters = {'J', 'a', 'v', 'a'};
        String text3 = new String(letters);
    }
}
