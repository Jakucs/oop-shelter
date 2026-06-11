package models;

public class Animal {
    private String name;
    private int age;
    private String species;

    public Animal(String name, int age, String species){
        this.name = name;
        this.age = age;
        this.species = species;
    }

    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public String getSpecies(){
        return this.species;
    }

    public String describe(){
        return (
                "Név: " + name + ", Faj: " + species + ", Kor: " + age
                );
    }


}
