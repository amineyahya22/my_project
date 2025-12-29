import java.util.Scanner;

public class methodeapp3 {

    static Scanner sc = new Scanner(System.in);

    public static int lectureN() {
        int n;
        do {
            System.out.println("donner le taille de tableau");
            n = sc.nextInt();
        } while (n <= 0);
        return n;
    }

    public static void remplireTab(int t[]) {
        for (int i = 0; i < t.length; i++) {
            do {
                System.out.println("donner l'élément numero " + (i + 1) + ":");
                t[i] = sc.nextInt();
            } while (t[i] <= 0);
        }
    }

    public static int[] creer_Tpair(int t[]) {
        int count = 0;
        for (int x : t)
            if (x % 2 == 0)
                count++;

        int[] Tpair = new int[count];
        int j = 0;
        for (int x : t)
            if (x % 2 == 0)
                Tpair[j++] = x;

        return Tpair;
    }

    public static int[] creer_Timpair(int t[]) {
        int count = 0;
        for (int x : t)
            if (x % 2 != 0)
                count++;

        int[] Timpair = new int[count];
        int j = 0;
        for (int x : t)
            if (x % 2 != 0)
                Timpair[j++] = x;

        return Timpair;
    }

    public static void affiche_Tab(int[] t) {
        for (int i = 0; i < t.length; i++)
            System.out.println("t[" + i + "] = " + t[i]);
    }
}
