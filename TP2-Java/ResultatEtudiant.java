
public class ResultatEtudiant {
    public static void main(String[] args) {
        double moyenne = Double.parseDouble(args[0]);
        if (moyenne <0 || moyenne>20) {
            System.out.println("Moyenne invalide, elle doit être comprise entre 0 et 20 .");
        }
        else if (moyenne< 10) {
            System.out.println("Ajourné");
        }
        else if (moyenne<12) {
            System.out.println("Passable");
        } else if (moyenne<14) {
            System.out.println("Assez Bien");
        } 
        else if (moyenne <16) {
            System.out.println("Bien");
        }
        else {
            System.out.println("Très Bien");
        }     
        }
    }
    

