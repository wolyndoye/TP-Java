public class AnalyseTexte {
    public static void main(String[] args) {
        String arg1 = args [0];
        int compteur = 0;
        for (int i = 0; i < arg1.length(); i++){
            System.out.println(arg1.charAt(i));
            if (arg1.charAt(i) == ' ') {
                compteur++;
            }
        }
        System.out.println("Le nombre d'espace est:" +compteur);
    }
}
