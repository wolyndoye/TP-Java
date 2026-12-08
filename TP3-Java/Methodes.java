 public class Methodes {

    public static void main(String[] args) {

        // Mission 4.1 : appels de calculerMontant
        double montant = calculerMontant(1500, 4);
        System.out.println(montant);

        double montant2 = calculerMontant(500, 10);
        System.out.println(montant2);

        // Mission 4.4 : combinaison des méthodes
        double montantAchat = calculerMontant(15000, 3);
        double remise = calculerRemise(montantAchat, 10);
        afficherResultat(montantAchat, remise);

        System.out.println();

        double montantAchat2 = calculerMontant(2500, 8);
        double remise2 = calculerRemise(montantAchat2, 5);
        afficherResultat(montantAchat2, remise2);
    }

    // Mission 4.1
    public static double calculerMontant(double prix, int quantite) {
        return prix * quantite;
    }

    // Mission 4.2
    public static double calculerRemise(double montant, double taux) {
        return montant * taux / 100;
    }

    // Mission 4.3
    public static void afficherResultat(double montantInitial, double remise) {
        double montantFinal = montantInitial - remise;
        System.out.println("Montant initial : " + montantInitial + " FCFA");
        System.out.println("Montant de la remise : " + remise + " FCFA");
        System.out.println("Montant final à payer : " + montantFinal + " FCFA");
    }
   
}