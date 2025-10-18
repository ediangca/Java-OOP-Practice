/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package joption;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author PEEDO
 */
public class JOption {

    public static void main(String[] args) {

        JLabel label = new JLabel("Do you want to proceed");
        int confirm = JOptionPane.showConfirmDialog(null, label, "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

//        System.out.println("Confirm value: " + confirm);

//        if (confirm == JOptionPane.YES_OPTION) {
//            System.out.println("You select YES. Proceeding...");
//        } else {
//            System.out.println("You select NO. Canceling...");
//        }
        //Arithmetic Operator - + - / *
        //logical Operator && || !
        //Relational > < >= <= ==

        //Conditional Operator
        System.out.println("You Select "
                + (confirm == JOptionPane.YES_OPTION
                        ? "YES. Proceeding..." : "NO. Canceling...")
        );

    }
}
