import java.awt.RenderingHints;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x ;
        System.out.println("donner le mois");
        x = sc.nextInt();
        switch(x){
            case 12,1,2:
                System.out.println("la saison hiver");
                break;
            case 3,4,5:
                System.out.println("la saison printemps");
                break;
            case 6,7,8:
                System.out.println("la saison ete");
                break; 
            case 9,10,11:
                System.out.println("la saison automne"); 
                break;
            default:
                System.out.println("erreur");
                break;                



        }
    }
    
}
