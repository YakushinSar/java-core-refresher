package lesson9;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {

    /*
    Задача 3:
    3.1 Создать класс Person.
    3.2 Создать HashSet в классе Main.
    3.3 Добавить к этому списку 3 объекта Person, вывести результат используя for each.
    3.4 Удалить 2 объекта из коллекции.
    3.5 Проверить, содержится ли оставшийся объект в коллекции.
     */

    public static void main(String[] args) {
        Person person = new Person("aaa", 1);
        Person person1 = new Person("bbb", 2);
        Person person2 = new Person("ccc", 3);

        //работаем в Set с типом который мы создали, Person
        Set<Person> people = new HashSet<>();
        people.add(person);
        people.add(person1);
        people.add(person2);
        System.out.println(people);
        System.out.println();

        for (Person p : people) {
            System.out.println(p);
        }
        System.out.println();

        people.remove(person);
        people.remove(person1);
        for (Person p : people) {
            System.out.println(p);
        }
        System.out.println()

        ;

        System.out.println(people.contains(person2));

        System.out.println();
        System.out.println("Задача 5");

        /*Задача 5:
        1.1 Создать список: номер карты и количество денег на карте, используя HashMap.
        1.2 Добавить к этому списку 3 записи.
        1.3 Удалить 2 записи.
        1.4 Вывести запись по ключу.
        1.5 Вывести список всех ключей.
        1.6 Вывести список всех сумм на картах.
        1.7 Проверить, содержится ли любой элемент в коллекции.

         */
        Map<String, Double> cards = new HashMap<>();
        cards.put("1234-1234-1234-1234", 1000.10);
        cards.put("5555-6666-1234-1234", 5000.80);
        cards.put("7777-1234-1234-8888", 100000.10);

        cards.remove("1234-1234-1234-1234");
        cards.remove("7777-1234-1234-8888");

        System.out.println(cards);

        System.out.println(cards.get("5555-6666-1234-1234"));
        System.out.println(cards.keySet());
        System.out.println(cards.values());
        System.out.println(cards.containsValue(5000.80));
    }
}
