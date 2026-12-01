public class GestionFacture {
     public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Erreur : il faut exactement 4 arguments.");
            return;
        }
        String Nom_Prod=args[0];
        Double Prix = Double.parseDouble(args[1]);
        int Qt = Integer.parseInt(args[2]);
        String TypeClient=args[3];
        if (Prix <= 0) {
            System.out.println("Erreur : le prix doit être positif.");
    
        }
        if (Qt <= 0) {
            System.out.println("Erreur : la quantité doit être positive.");
    
        }
        if (!TypeClient.equals("Standard") && !TypeClient.equals("Fidele") && !TypeClient.equals("Premium")) {
            System.out.println("Erreur : type de client inconnu.");
    
        }
        double total_m = Prix*Qt;
        double TauxCommercial;
if (total_m < 25000) 
    TauxCommercial=0;
 else if (total_m < 50000) 
    TauxCommercial=5;
 else if (total_m < 100000) 
    TauxCommercial=10;
 else 
    TauxCommercial=15;

double RemiseCommerciale = total_m * TauxCommercial / 100;
double tauxClient = 0;
switch (TypeClient) {
    case "Standard":
        tauxClient = 0;
        break;
    case "Fidele":
        tauxClient = 5;
        break;
    case "Premium":
        tauxClient = 10;
}
double remiseSupp = total_m * tauxClient / 100;
double totalRemises = RemiseCommerciale + remiseSupp;
double montantFinal = total_m - totalRemises;
System.out.println("Le produit acheté est" +Nom_Prod);
        System.out.println("Son prix est:" +Prix);
        System.out.println("La quantité achetée est:" +Qt);
        System.out.println("Le type de client est " +TypeClient);
        System.out.println("Le montant initial est:" +total_m);
        System.out.println("Le taux et le montant de la remise commerciale sont" +TauxCommercial+ "et" +RemiseCommerciale);
        System.out.println("Le taux et le montant de la remise supplémentaire sont" +tauxClient+ "et" +remiseSupp);
        System.out.println("Le montant total des remises est" +totalRemises);
        System.out.println("Le montant final est" +montantFinal);

    }
}    

