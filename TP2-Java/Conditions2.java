public class Conditions2 {
    public static void main(String[] args){
    int age = 20;
    boolean inscrit = true;
    boolean boursier = false;
    System.out.println (age >= 18 && inscrit);
    System.out.println (age >= 18 || inscrit);
    System.out.println(!inscrit);
    System.out.println(age >= 18 && inscrit && boursier);
}
}
