/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author PEEDO
 */
public class Person {
    private int age;

    
    public void setAge(int age) { //wrtite only
        if(age >= 0){
            this.age = age;
        }
    }

    public int getAge() { //read only
        return age;
    }
}



