public class Main {

    public static void main(String[] args) {

        Bacteria bacteria = new Bacteria();

        Animal animal = new Animal(1, 1, 1,
                5, "Animal");

        Animal b = animal.getAnimal();

        Dog dog = new Dog(8, 20, "Yorkie",
                2, 4, 1, 20, "silky");


        Animal c = dog.getAnimal();
        
        Dog d = dog.getAnimal();

        System.out.println("Animal object dog call, " + c.getAnimal());
        System.out.println("Dog Object, dog call, " + d.getAnimal());


        dog.eat();
//        dog.move(5);

        dog.walk();
        dog.run();
    }
}
