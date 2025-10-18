/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.polymorphism.dynamic;

/**
 *
 * @author PEEDO
 */
class TestBirdDynamic {

    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        myAnimal.eat();
        Bird myBird = new Bird();
        myBird.eat();
    }
}
