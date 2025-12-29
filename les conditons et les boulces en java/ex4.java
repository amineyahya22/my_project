import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,i,s;String ch;
        do { 
            System.out.println("donner un nbre");
            n = sc.nextInt();
        } while (n<0);s=1;
        if (n==0) {
             System.out.println("0!=1");  
        }
        else{
            ch="";
            for(i=1;i<=n;i++){
            s = s*i;
            ch=ch+i+"*";



        }
        System.out.println(n+"!"+"="+ch+"="+s);
    }
    }
    
}
