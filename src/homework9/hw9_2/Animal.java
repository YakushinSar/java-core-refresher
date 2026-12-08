package homework9.hw9_2;

import java.util.LinkedList;

public class Animal {

    /*
Задача 2:
Создать класс, который будет хранить в себе коллекцию с названиями животных. Реализовать методы удаления и добавления
животных по следующим правилам: добавляется всегда в начало коллекции, а удаляется всегда из конца. Показать работу
объекта этого класса в main методе другого класса.
*/
    LinkedList<String> animalList = new LinkedList<>();

    void addAnimal(String animal) {
        animalList.addFirst(animal);
        System.out.println("Добавлено: " + animal);
    }

    void removeAnimal() {
        if (animalList.isEmpty()) {
            System.out.println("Нечего удалять");
        } else {
            System.out.println("Удалено: " + animalList.removeLast());
        }
    }
}
