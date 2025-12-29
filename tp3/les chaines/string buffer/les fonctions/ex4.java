import java.util.Scanner;
public class ex4 {
    public  static int  lectureN(){
        Scanner sc = new Scanner(System.in);
    
       int n;
        do { 
            System.out.println("enter un entier positif :");
            n = sc.nextInt();
        } while (n<0);  
        return n;
    
    }
    public static boolean EstArmstrong(int n){//un nombre est dit un nombre d'Armstrong s'il est égal à la somme de ses chiffres élevés à la puissance du nombre de chiffres.
        int originalN = n;
        int sum = 0;
        int digits = 0;
        while (n != 0) {
            n /= 10;
            digits++;
        }
        n = originalN;
        while (n != 0) {
            int digit = n % 10;
            sum += Math.pow(digit, digits);
            n /= 10;
        }
        return sum == originalN;        

    }
}    
