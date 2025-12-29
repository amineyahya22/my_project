import java.util.*;
public class ex1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,x;
       ArrayList<Integer> notes =new ArrayList<>();
        do { 
            System.out.println("donner n");
            n = sc.nextInt();
        } while (n<0);
        int s=0;
        for (int i = 0; i < n; i++) {
            
              do { 
                System.out.println("donner la note " + (i + 1) + ":");
                x = sc.nextInt();
            } while (x < 0 || x > 20);
            notes.add(x);
         
        }
        Iterator<Integer> it = notes.iterator();
        while (it.hasNext()) {
            int d=it.next();
            s = s+d;
            System.out.println(d);
        }
        int max=Collections.max(notes);
        System.out.println("la note max est :"+max);
        double m = s / n;
        System.out.println("la moyenne est :"+m);
        System.out.println("donner la  note pour supprimer:");
        int sup = sc.nextInt();
        if(notes.contains(sup)){
            Iterator<Integer> it2 = notes.iterator();
            while (it2.hasNext()) {
                int k=it2.next();
                if(k==sup){
                    it2.remove();
                }
            }
            System.out.println("note supprimee");
        }else{
            System.out.println("note non trouvee");
        }
        System.out.println("les notes apres suppression:"+notes);
        Collections.sort(notes);
        
        while (it.hasNext()) {
           int w=it.next();
            if(w>18){
            notes.remove(w);
        }else{
            System.out.println("aucune note supprimee");
        }
    
    }
        System.out.println("donner une valeur h:");
        int h = sc.nextInt();
        if(notes.contains(h)){
            System.out.println("la position de h est :"+notes.indexOf(h));
        }else{
            System.out.println("h n'existe pas dans la liste");
        }
        System.out.println("donner une autre note");
        int y = sc.nextInt();


    }
}
