/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palindrom;

import java.util.Scanner;

/**
 *
 * @author Weylen
 */
public class Palindrom {
    
    public static boolean isPalindrome(String s) {
        s = s.replaceAll("\\s+", "").toLowerCase();

        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Zadavej retezce (prazdna radka = konec):");

        while (true) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;

            if (isPalindrome(line)) {
                System.out.println("-> Palindrom");
            } else {
                System.out.println("-> Neni palindrom");
            }
        }

        System.out.println("Konec programu.");
    }
}
