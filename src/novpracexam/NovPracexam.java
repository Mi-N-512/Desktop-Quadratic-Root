/* Contributor 2nd november 2020
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novpracexam;

import javax.swing.*;

/**
 *
 * @author Contributor
 */
public class NovPracexam {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       double a =0;
       double b =0;
       double c =0;
       double complete = 0;
        
     a = Double.parseDouble (JOptionPane.showInputDialog("Please enter a value for a"));
     b = Double.parseDouble (JOptionPane.showInputDialog("Please enter a value for b")); 
     c = Double.parseDouble (JOptionPane.showInputDialog("Please enter a value for c"));       
        
        complete = ((-b)+(Math.sqrt (Math.pow(b,2)-(4*a*c))))/(2*a);
        
        if (a !=0) {
            System.out.println("The result of completing the squares is" + complete);  
        }else{
            System.out.println("This is not a quadratic equation.");
        }
    }
    
}
