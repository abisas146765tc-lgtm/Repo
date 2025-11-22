//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Ben",3, "Pomeranian");
        Dog dog2 = new Dog("Coco",1,"Beagle");

        Cat cat1 = new Cat("James",2,"White");
        Cat cat2 = new Cat("Bucky",4,"Black");

        dog1.makeSound();
        cat1.makeSound();

        System.out.println();

        dog2.makeSound();
        cat2.makeSound();

        System.out.println();

        dog1.fetch();
        cat1.scratch();

        System.out.println();

        dog2.fetch();
        cat2.scratch();
        }
    }
