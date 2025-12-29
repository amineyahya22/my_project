import java.util.Scanner;
public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,i;
        String ch;
        do { 
            System.out.println("donner le nombre de lignes:");
            n=sc.nextInt();
        } while (n<=0);
        ch="";
        for(i=1;i<=n;i++){
          ch=ch+"*" ;
           System.out.println(ch);
        }

    }
    
}
