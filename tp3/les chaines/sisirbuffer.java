import java.util.Scanner;
public class sisirbuffer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("veuillez saisir une phrase : ");
    
        StringBuffer ch = new StringBuffer(sc.nextLine());
        System.out.println("le contenu du StringBuffer est : " + ch);
        sc.close();


    }
    
    
}
