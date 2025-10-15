import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       String ch;
       char c;
        do { 
            System.out.println("donner une chaine de caractere");
            ch = sc.nextLine();
        } while (ch.length()>50);
        int n = 0;
   
    
        for(int i = 0; i< ch.length(); i++){
        if(Character.isLowerCase(ch.charAt(i))){
            n++;
            System.out.println("lee nbre de lettres minuscules est : " + n);

        }

    }

    