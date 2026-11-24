public class Arguments {
    public static void main(String[] args) {
        String produit = args[0];
        double prix = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);

        System.out.println("Produit : " + produit);
        System.out.println("Prix * 2 : " + (prix * 2));
        System.out.println("Quantite + 1 : " + (quantite + 1));
    }
}
