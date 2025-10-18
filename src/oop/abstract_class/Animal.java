/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.abstract_class;

/**
 *
 * @author PEEDO
 */
abstract class Animal {
// abstract methods
    abstract void move();

    abstract void eat();
    
    abstract void sleep();
// concrete method

    void label() {
        System.out.println("Animal's data:");
    }
}
