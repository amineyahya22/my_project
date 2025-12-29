import java.util.Scanner;
public class app5{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n;int i ;
        
        do { 
            System.out.println("donner des nbres positifs");
            n=sc.nextInt();  
        } while (n<=0);
        int[]tab1 = new int[n];
        int[]tab2 = new int[n];
        int[] tab = new int[n];
        for(i = 0 ;i<n ;i++){
            do{
            System.out.println("donner les elements" +(i+1)+":" );
            tab[i] = sc.nextInt();}
            while(tab[i]<=0);}
                if(tab[i]%2==0){
                    tab1[i]=tab[i];
                }else{
                    tab2[i]=tab[i];
                }
           
        
        sc.close();
        

        
    }
}
