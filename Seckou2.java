import java.util.Scanner;  

public class Seckou2 {
    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        String phrase = "";

        while (!phrase.equals("quit")) {
            System.out.print("Entrez une phrase (ou 'quit' pour sortir) : ");
            phrase = clavier.nextLine(); 
            
            if (!phrase.equals("quit")) {
                System.out.println("Vous avez dit : " + phrase);
            }
        }
        clavier.close();
        System.out.println("Programme terminé.");
    }
}