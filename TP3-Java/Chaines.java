public class Chaines {
    public static void main(String[] args) {
        String texte =" Programmation Java ";
        texte=texte.trim();
        System.out.println(texte); 
        System.out.println(texte.length());
        System.out.println(texte.toLowerCase());  
        System.out.println(texte.charAt(0)); 
        System.out.println(texte.charAt(texte.length()-1));
        System.out.println(texte.substring(0,4));
        System.out.println(texte.contains("Java"));
        String typeClient1 = "Premium";
        String typeClient2 = "premium";
        System.out.println(typeClient1.equals(typeClient2));
        System.out.println(typeClient1.equalsIgnoreCase(typeClient2));
    }
}
