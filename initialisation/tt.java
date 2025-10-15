
import java.util.Scanner;
public class tt{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char  x;
        x = sc.next().charAt(0);
        if(Character.isLetter(x)){
            if (Character.isUpperCase(x)){
                System.out.println("la lettre est majuscule");}
                else {
                    System.out.println("la lettre est miniscule");
                }

            }
            else{System.out.println("n'est pas un lettre");}
        }

    }
