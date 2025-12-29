import java.util.Scanner;
public class ex6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch;
        do {
            System.out.println("donner un verbe");
            ch = sc.nextLine();
        } while (!ch.endsWith("er") );
        StringBuffer ch2 = new StringBuffer(ch); 
        for(int j = 0 ; j<=6 ; j++) {
            switch (j) {
            case 1:
                ch2.replace(ch.length()-2,ch.length() ,"e");
                System.out.println(ch2);
                break;
            case 2:
            
                ch2.replace(ch.length()-2,ch.length() ,"es"); 
                System.out.println(ch2); 
                break;
            case 3:
                ch2.replace(ch.length()-2,ch.length() ,"e");
                System.out.println(ch2); 
                  break; 
            case 4:
                ch2.replace(ch.length()-2,ch.length() ,"ons");
                System.out.println(ch2);   
                break;
            case 5:
                ch2.replace(ch.length()-2,ch.length() ,"ez");
                System.out.println(ch2);
               break;
            case 6:    
                ch2.replace(ch.length()-2,ch.length() ,"ent");
                System.out.println(ch2);
                break;


            default:
        }
         ch2 = new StringBuffer(ch);
    }
   
}
    }
    

