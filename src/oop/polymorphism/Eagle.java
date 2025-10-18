/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.polymorphism;

/**
 *
 * @author PEEDO
 */
public class Eagle extends Bird {

    @Override
    public void fly() {
        System.out.println("The eagle is flying.");
    }
    
    
    public static void main(String[] args) {
        Eagle e = new Eagle();
        e.fly();
    }

}
