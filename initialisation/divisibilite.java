import java.util.Scanner;
public class divisibilite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = a%10 ;
        if ( a % b == 0){
            System.out.println("le nbre est divisible");}
        else{
            System.out.println("le nbre n'est pas divisible");

        }     


       
        

    }
    
}
