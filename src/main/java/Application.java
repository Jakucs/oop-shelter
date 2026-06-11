import models.Animal;
import models.Shelter;

import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        System.out.println("helo");
        Shelter shelter = new Shelter("Pamkutya menedék alapítvány");
        Animal animal = new Animal("Bodrogi", 3, "Német-Juhász");
        Animal animal2 = new Animal("Blöki", 7, "Uszkár");
        Animal animal3 = new Animal("Kamat", 10, "Bolognese");
        Animal animal4 = new Animal("Blöki", 7, "Uszkár");
        shelter.addAnimal(animal);
        shelter.addAnimal(animal2);
        shelter.addAnimal(animal3);
        shelter.addAnimal(animal4);

        System.out.println(shelter.listAnimals());
        System.out.println(shelter.findByName("Blöki"));
    }
}
