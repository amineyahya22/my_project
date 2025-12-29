import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch,ch1,ch2;
        ch1="";
        ch2="";
        do { 
            System.out.println("donner une chaine de caractere");
             ch = sc.nextLine();
        } while (ch.length()>30);
        System.out.println("chiane originale :" +ch);
        int x = 0;
        while (ch.length()!=0){
            ch1= ch.substring(0, 1);
            x = (int) ch.charAt( 0) + 3;
            ch = ch.substring(1);
            ch2 = ch2 + (char) x;


        }
        System.out.println("chaine transforme est :" + ch2);
        sc.close();

    }
    
}
