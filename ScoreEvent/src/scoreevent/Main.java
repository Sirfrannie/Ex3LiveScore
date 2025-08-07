/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package scoreevent;

import java.util.Scanner;
/**
 *
 * @author 66050033 Kittikun Jaroomkluea
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ScoreSource source = new ScoreSource();
        ScoreListener s1 = new Subscriber();
        ScoreListener s2 = new Subscriber();

        source.registerListener(s1);
        source.registerListener(s2);

        Scanner sc = new Scanner(System.in);
        String input;
        
        while (true){
            System.out.printf("Enter Score:");
            input = sc.nextLine().trim();
        
            if (input.equals("")){
                break;
            }

            source.setScore(input);
        }

        sc.close();
    }
    
}
