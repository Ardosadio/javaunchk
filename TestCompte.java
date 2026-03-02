public class TestCompte {
    public static void main(String[] args) {
        Compte monCompte = new Compte("0121 45GH", "Bidia DOUCOURE", 100000);

        monCompte.deposer(50000);

        System.out.println("Solde actuel : " + monCompte.getSolde() + " FCFA");

        monCompte.retrait(2000);

        monCompte.infos();
    }
}