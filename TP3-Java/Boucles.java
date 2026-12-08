public class Boucles {
    public static void main(String[] args) {
        System.out.println("Les nombres de 1 à 10 sont:");
        for (int i = 1; i <= 10; i++) {
        System.out.println(i);
        }
        System.out.println("Les nombres pairs compris entre 2 et 20 sont:");
        for (int i = 2; i <= 20; i+=2) {
        System.out.println(i);
        }
        int compteur = 10;
        while (compteur >= 1) {
            System.out.println(compteur);
            compteur--;
            
        }
        int compteurDoWhile = 3;
        do{
            System.out.println(compteurDoWhile);
            compteurDoWhile++;
          }  while (compteurDoWhile <= 5);
        
        int nbre = Integer.parseInt (args[0]);
        int res = 0;
        for(int a = 1; a <= nbre; a++ ){
            res = res + a;
        }
        System.out.println("Le resultat de la somme est" +res);
    }
}