import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {
        int x,y;
        Scanner  sc =  new Scanner (System.in );
        x = sc.nextInt();
        y = sc.nextInt();
        System.out.println("x = " + x + " y = " + y );//x = 5 y = 6
        x = x + y ;
        y = x - y ;
        x = x - y ;
        System.out.println("x = " + x +  " y = " + y );//x = 5 y = 6
    }

    
}
