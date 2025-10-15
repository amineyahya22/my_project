import java.util.Scanner;
public class nnn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("donner une chaine");
        String ch = sc.nextLine();
        
        
        System.out.println("donner un caractere");
        char s = sc.next().charAt(0);
        int x = 0;
        for (int i = 0; i<ch.length() ; i++) {
            if(ch.charAt(i)==s){
                x = x+1;
            } 
        }
        if(x == 0){
            System.out.println("n'existe pas");
        }else{
            System.out.println("le caractere"+s+ "' apparaît " + x + " fois.");

        }
    }
}