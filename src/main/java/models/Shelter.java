package models;

import java.util.ArrayList;

public class Shelter {
    public String name;
    public ArrayList<Animal> animals;

    public Shelter(String name){
        this.name = name;
        this.animals = new ArrayList<>();
    }

    public void addAnimal(Animal animal){
        animals.add(animal);
    }

    public String listAnimals(){
        ArrayList<String> animalNames = new ArrayList<>();
        for(Animal animal: animals){
            animalNames.add(animal.name);
        }
        return String.join(", ", animalNames);
    }
}
