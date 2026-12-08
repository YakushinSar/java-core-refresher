package homework9.hw9_2;

public class Main {

    public static void main(String[] args) {
        Animal a = new Animal();

        a.addAnimal("Cat");
        a.addAnimal("Dog");
        a.addAnimal("Bird");

        System.out.println(a.animalList);
        System.out.println();

        a.removeAnimal();
        a.removeAnimal();
        a.removeAnimal();
        System.out.println(a.animalList);
        a.removeAnimal();

    }
}
