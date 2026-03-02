import java.util.Scanner;

public class TestPersonne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Combien de personnes à créer ? ");
        int nb = sc.nextInt();
        sc.nextLine(); 

        Personne[] liste = new Personne[nb];

        for (int i = 0; i < nb; i++) {
            System.out.println("\nSaisie personne n°" + (i + 1));
            System.out.print("Nom : ");
            String n = sc.nextLine();
            System.out.print("Prénom : ");
            String p = sc.nextLine();
            System.out.print("Année de naissance : ");
            int a = sc.nextInt();
            sc.nextLine(); 

            liste[i] = new Personne(n, p, a);
        }

        System.out.println("\n--- Résultats ---");
        for (int i = 0; i < nb; i++) {
            liste[i].afficher();
        }
        sc.close();
    }
}