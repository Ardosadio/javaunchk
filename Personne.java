public class Personne {
    String nom;
    String prenom;
    int anneeNaissance;

    public Personne(String n, String p, int annee) {
        this.nom = n;
        this.prenom = p;
        this.anneeNaissance = annee;
    }

    public void afficher() {
        System.out.println("Nom : " + nom + ", Prénom : " + prenom + ", Année : " + anneeNaissance);
    }
}