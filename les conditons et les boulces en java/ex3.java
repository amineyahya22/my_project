import java.util.Scanner;
public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n;
        do{
            System.out.println("enter un nombre compris entre 1et10");
            n = sc.nextInt();          
        }while((n>1)&(n>10));
        for (i=1;i<11;i++){
            System.out.println(n+"*"+i+"="+n*i);


        }

    }
    
}
