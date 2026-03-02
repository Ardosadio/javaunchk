import java.util.Scanner;

public class ProgrammeDAB {
    public static void main(String[] args) {
        // Initialisation du Scanner pour la saisie clavier [cite: 10, 11]
        Scanner sc = new Scanner(System.in);
        
        // Création d'une instance de la classe Compte (Exercice 7) [cite: 39]
        // On utilise les données d'exemple du TP [cite: 20]
        Compte monCompte = new Compte("0121 45GH", "Bidia DOUCOURE", 15000000);
        
        int choix = 0;

        // Boucle pour réafficher le menu après chaque choix (Exercice 6) 
        // Le programme s'arrête quand l'utilisateur saisit 5 
        while (choix != 5) {
            // Affichage du menu décrit dans le TP [cite: 27, 28, 29, 30, 31, 32]
            System.out.println("\n--- DISTRIBUTEUR AUTOMATIQUE ---");
            System.out.println("1- Information sur le compte");
            System.out.println("2- Solde");
            System.out.println("3- Depot");
            System.out.println("4- Retrait");
            System.out.println("5- Quitter");
            System.out.print("Entrez votre choix : ");
            
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    // Affiche les informations (RIB) [cite: 22, 27]
                    monCompte.infos();
                    break;

                case 2:
                    // Affiche uniquement le solde [cite: 28]
                    System.out.println("Solde actuel : " + monCompte.getSolde() + " FCFA");
                    break;

                case 3:
                    // Demande la valeur à déposer (Exercice 7) [cite: 39]
                    System.out.print("Montant à déposer : ");
                    int montantD = sc.nextInt();
                    monCompte.deposer(montantD);
                    System.out.println("Vous avez fait le choix 3. Dépôt réussi."); // [cite: 34]
                    break;

                case 4:
                    // Demande la valeur à retirer (Exercice 7) [cite: 39]
                    System.out.print("Montant à retirer : ");
                    int montantR = sc.nextInt();
                    boolean succes = monCompte.retrait(montantR);
                    if (succes) {
                        System.out.println("Retrait effectué.");
                    }
                    break;

                case 5:
                    // Quitter le programme [cite: 31, 38]
                    System.out.println("Fin du programme. Au revoir !");
                    break;

                default:
                    // Message d'erreur pour choix invalide [cite: 36, 37]
                    System.out.println("Vous devez entrer un choix valide! (ex: 1)");
                    break;
            }
        }
        
        sc.close();
    }
}