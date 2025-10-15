import java.util.Scanner();
public class pp {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("donner une lettre");
        char n ;
        n = sc.next.charAt();
        if (n>=65) && (n<=91){
            System.out.println( "le lettre est majuscule" );
        }
        else if (n>= 97) && (n<= 122) {
            System.out.println("le lettre est miniscule");
            else {
                System.out.println("le lettre n'est pas alphabetique"); 
            }
        }


    }

    
}
