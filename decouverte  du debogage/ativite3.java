import java.util.Scanner;
import java.util.StringTokenizer;
public class ativite3 {
    public static void main(String[] args) {
        String phrase = "java est amusant";
        StringBuffer sb = new StringBuffer(phrase); 
        sb.reverse();
        System.out.println("phrase inversee : " +sb);
        StringTokenizer st = new StringTokenizer(phrase," ");
        int compteur = 0;
        while (st.hasMoreTokens()) {
            String mot = st.nextToken();
            compteur++;}
            System.out.println(" nbre de mot " + compteur + " : " + compteur);
        }
    }