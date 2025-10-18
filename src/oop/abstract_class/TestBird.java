/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.abstract_class;

/**
 *
 * @author PEEDO
 */
public class TestBird {
    
    public static void main(String[] args) {
        Animal bird = new Bird();
        
        bird.label();
        bird.move();
        bird.eat();
    }
}
