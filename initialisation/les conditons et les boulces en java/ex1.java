import java.util.Scanner;
public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n;
        System.out.println("donner la temperature");
        n = sc.nextDouble();
        if (n<=0){
            System.out.println("glace");
        }else if((n>0)&(n<=100 )) {
            System.out.println("eau");

        }
        else{
            System.out.println("vapeur");
        }




    }
}