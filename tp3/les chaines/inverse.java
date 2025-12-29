import java.util.Scanner;
public class inverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch = sc.nextLine();
        String ch1="";
        for(int i = 0 ; i<ch.length() ; i++){
            ch1 = ch.charAt(i) + ch1;

        } 
        System.out.println(ch);
        System.out.println(ch1);
        if(ch1.equals(ch)){
            System.out.println("palindrome");
        } else{
            System.out.println("non palindrome");
        }

    }
    
}
