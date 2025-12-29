import java.util.Scanner;
public class ex7 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("donner un nbre");
        n = sc.nextInt();
        if (n%2==0){
            System.out.println("le nbre est pair");
        }
        else{
            System.out.println("le nbre est impair");
        }
        



    }
}
