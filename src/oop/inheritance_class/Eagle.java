/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.inheritance_class;

/**
 *
 * @author PEEDO
 */
class Eagle extends Bird { //Child

    public String name = "eagle";
    public int lifespan = 15;
    
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        System.out.println("Name: "+ eagle.name);
        System.out.println("Lifespan: "+ eagle.lifespan);
        System.out.println("Reproduction: "+ eagle.reproduction);
        System.out.println("OuterCovering: "+ eagle.outerCovering);
        eagle.flyUp();
        eagle.flyDown();
        
    }
}
