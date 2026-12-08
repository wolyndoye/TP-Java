public class GestionFacture {

    public static void main(String[] args) {

        // 1. Vérifier le nombre d'arguments (avant toute récupération)
        if (args.length != 4) {
            System.out.println("Erreur : 4 arguments attendus.");
            return;
        }

        // 2. Récupérer et convertir les données
        String nom = args[0];
        double prix = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        // 3. Nettoyer les chaînes
        nom = normaliserNomProduit(nom);
        typeClient = typeClient.trim();

        // 4. Vérifier la validité
        double tauxRemiseClient = determinerTauxRemiseClient(typeClient);
        if (!verifierDonnees(nom, prix, quantite, tauxRemiseClient)) {
            return;
        }

        // 5. Produire la facture
        afficherFacture(nom, prix, quantite, typeClient);
    }

    public static String normaliserNomProduit(String nom) {
        return nom.trim();
    }

    public static boolean verifierDonnees(String nom, double prix,
            int quantite, double tauxRemiseClient) {

        if (nom.length() == 0) {
            System.out.println("Erreur : le nom du produit est vide.");
            return false;
        }
        if (prix <= 0) {
            System.out.println("Erreur : le prix unitaire doit être strictement positif.");
            return false;
        }
        if (quantite <= 0) {
            System.out.println("Erreur : la quantité doit être strictement positive.");
            return false;
        }
        if (tauxRemiseClient < 0) {
            System.out.println("Erreur : type de client inconnu (Standard, Fidele ou Premium).");
            return false;
        }
        return true;
    }

    public static double calculerMontantInitial(double prix, int quantite) {
        return prix * quantite;
    }

    public static double determinerTauxRemiseCommerciale(double montant) {
        if (montant < 25000) {
            return 0;
        } else if (montant < 50000) {
            return 5;
        } else if (montant < 100000) {
            return 10;
        } else {
            return 15;
        }
    }

    public static double determinerTauxRemiseClient(String typeClient) {
        String type = typeClient.trim();
        if (type.equalsIgnoreCase("Standard")) {
            return 0;
        } else if (type.equalsIgnoreCase("Fidele")) {
            return 5;
        } else if (type.equalsIgnoreCase("Premium")) {
            return 10;
        }
        return -1;
    }

    public static double calculerRemise(double montant, double taux) {
        return montant * taux / 100;
    }

    public static void afficherFacture(String nom, double prix,
            int quantite, String typeClient) {

        double montantInitial = calculerMontantInitial(prix, quantite);

        double tauxCommercial = determinerTauxRemiseCommerciale(montantInitial);
        double remiseCommerciale = calculerRemise(montantInitial, tauxCommercial);

        double tauxClient = determinerTauxRemiseClient(typeClient);
        double remiseClient = calculerRemise(montantInitial, tauxClient);

        double totalRemises = remiseCommerciale + remiseClient;
        double montantFinal = montantInitial - totalRemises;

        System.out.println("===== FACTURE =====");
        System.out.println("Produit : " + nom);
        System.out.println("Prix unitaire : " + prix + " FCFA");
        System.out.println("Quantité : " + quantite);
        System.out.println("Type de client : " + typeClient);
        System.out.println("Montant initial : " + montantInitial + " FCFA");
        System.out.println("Remise commerciale (" + tauxCommercial + " %) : " + remiseCommerciale + " FCFA");
        System.out.println("Remise client (" + tauxClient + " %) : " + remiseClient + " FCFA");
        System.out.println("Total des remises : " + totalRemises + " FCFA");
        System.out.println("Montant final à payer : " + montantFinal + " FCFA");
    }
}
