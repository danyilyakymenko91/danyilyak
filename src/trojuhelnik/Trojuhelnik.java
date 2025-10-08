/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trojuhelnik;
import java.util.Scanner;

/**
 *
 * @author Weylen
 */
public class Trojuhelnik {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Zadejte souřadnice bodu A (x y):");
        double a_x = scanner.nextDouble();
        double a_y = scanner.nextDouble();
        
        System.out.print("Zadejte souřadnice bodu B (x y):");
        double b_x = scanner.nextDouble();
        double b_y = scanner.nextDouble();
        
        System.out.print("Zadejte souřadnice bodu C (x y):");
        double c_x = scanner.nextDouble();
        double c_y = scanner.nextDouble();
        
        double a = Math.sqrt(Math.pow(b_x - c_x, 2) + Math.pow(b_y - c_y, 2));
        double b = Math.sqrt(Math.pow(a_x - c_x, 2) + Math.pow(a_y - c_y, 2));
        double c = Math.sqrt(Math.pow(a_x - b_x, 2) + Math.pow(a_y - b_y, 2));
        
        double obvod = a + b + c;
        
        double s = obvod / 2;
        double obsah = Math.pow(s * (s - a) * (s - b) * (s - c), 0.5);
        System.out.print("Obvod trojuhelnika: ");
        System.out.print(obvod);
        System.out.print("Obsah trojuhelnika: ");
        System.out.print(obsah);
        
        
        
        
        
        
    }
    
}
