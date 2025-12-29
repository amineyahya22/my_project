public class ex1 {
    public static void main(String[] args) {
        int A,B;
        A = 7;
        B = 18; 
        System.out.println("A = " + A +"B = " +B);
        A += B; // A = 7B = 18
        System.out.println("A = " + A +"B = " +B);
        B-= 8;//A = 25B = 18
        System.out.println("A = " + A +"B = " +B);
        A *= B;//A = 25B = 10
        System.out.println("A = " + A +"B = " +B);
        A /= 2;//A = 250B = 10
        System.out.println("A = " + A +"B = " +B);  
        A %= 2;//A = 125B = 10
    }
    
}
