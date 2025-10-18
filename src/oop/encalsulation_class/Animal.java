/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.encalsulation_class;

/**
 *
 * @author PEEDO
 */
class Animal {

    public String name;
    private double averageWeight;
    private int numberOfLegs;

    String word = "1";
    int number = Integer.parseInt(word);
    
// Getter methods
    public String getName() {
        return name;
    }

    public double getAverageWeight() {
        return averageWeight;
    }

    public int getNumberOfLegs() {
        return numberOfLegs;
    }

// Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAverageWeight(double averageWeight) {
        this.averageWeight = averageWeight;
    }

    public void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }
}

class Temporary {

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.setName("Dog");
        animal.setAverageWeight(20.5);
        animal.setNumberOfLegs(4);

        System.out.println(animal.getName());
        System.out.println(animal.getAverageWeight());
        System.out.println(animal.getNumberOfLegs());

        System.out.println(animal.name);
    }
}
