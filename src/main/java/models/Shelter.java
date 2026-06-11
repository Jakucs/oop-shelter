package models;

import java.util.ArrayList;

public class Shelter {
    private String name;
    private ArrayList<Animal> animals;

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
            animalNames.add(animal.getName());
        }
        return String.join(", ", animalNames);
    }

    public Animal findByName(String name){
            for(Animal animal: animals){
                if(animal.getName().equals(name)){
                    return animal;
                }
            }
            return null;
    }
}
