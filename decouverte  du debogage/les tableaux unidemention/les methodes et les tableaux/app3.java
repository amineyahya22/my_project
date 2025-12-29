import java.util.Scanner;

public class app3 {
    public static void main(String[] args) {
       
        int n=methodeapp3.lectureN();
        int[] t=new int[n];
        methodeapp3.remplireTab(t); 
        int[] Tpair = methodeapp3.creer_Tpair(t);
        int[] Timpair = methodeapp3.creer_Timpair(t);
        System.out.println("Tableau des nombres pairs");
        methodeapp3.affiche_Tab(Tpair);
        System.out.println("Tableau des nombres impairs");
        methodeapp3.affiche_Tab(Timpair);
    }
}