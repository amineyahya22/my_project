import java.util.Scanner;
public class ex5 {
    int x = ex1.lectureN();
    public static int calculevaleur(int x){
        if(x == 0){
            return 0;
        }else {
            return (x*x-1) + calculevaleur(x-1);

        }
    }public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner un entier n : ");
        int x = sc.nextInt();

        int res = calculevaleur(x);
        System.out.println("La valeur de  " + x + " est : " + res);
    }

    
}
