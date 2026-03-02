public class Compte {
    String numero;
    String titulaire;
    int solde;

    public Compte(String numero, String titulaire, int soldeInitial) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    void deposer(int d) {
        this.solde += d;
    }

    boolean retrait(int r) {
        if (r <= this.solde) {
            this.solde -= r;
            return true;
        } else {
            System.out.println("Solde insuffisant !");
            return false;
        }
    }

    int getSolde() {
        return this.solde;
    }

    void infos() {
        System.out.println("Compte numero: " + numero + 
                           ", titulaire: " + titulaire + 
                           ", Solde: " + solde + " FCFA");
    }
}