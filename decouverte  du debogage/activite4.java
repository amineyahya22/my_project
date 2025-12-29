import java.util.Scanner;
public class activite4 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Entrez un nbre entier : ");
      int n = sc.nextInt();
      int somme = 0;
        for (int i = 1; i <= n; i++) {
            somme = somme + i;
        }
        System.out.println("La somme des nbre de 1 a " + n + " est : " + somme);
      sc.close();
    }
    
}
