public class GestionFacture {
    public static void main(String[] args) {
        String Nom_Prod=args[0];
        Double Prix = Double.parseDouble(args[1]);
        int Qt = Integer.parseInt(args[2]);
        double total_m = Prix*Qt;
        System.out.println("Le produit acheté est" +Nom_Prod);
        System.out.println("Son prix est:" +Prix);
        System.out.println("La quantité achetée est:" +Qt);
        System.out.println("Le montantv total est:" +total_m);

    }
}
