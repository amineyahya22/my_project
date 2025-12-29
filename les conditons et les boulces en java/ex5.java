import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x,a;
        do { 
            System.out.println("donner le nombre de mois");
            x=sc.nextInt();
        } while ((x>12)&&(x<0));
         do { 
            System.out.println("donner le nombre d'année");
            a=sc.nextInt();
        } while (x<0);
        switch (x) {
            case 1,3,5,7,8,10,12 :
            System.out.println(" le nombre de jours est:31");   
                break;
            case 4,6,11:
            System.out.println("le nombre de jours est:30");
                break;
            case 2:
            if(a%4==0){
                System.out.println("le nombre de jours est:29");
                break;
            }
            else{
                System.out.println("le nombre de jours est:28");
                break;
            }
            default:
            System.out.println("erreur");
            break; 

        }

       
      



    }
}
