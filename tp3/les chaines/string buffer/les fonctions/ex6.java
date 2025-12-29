import java.util.Scanner;
public class ex6 {
    int n = ex1.lectureN();
    public static int fact(int N){
        if (N==0){
            return 1;
        } else {
            return N*fact(N-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner un entier n : ");
        int N = sc.nextInt();

        int resultat = fact(N);
        System.out.println("La factorielle de " + N + " est : " + resultat);
    }
    
}
