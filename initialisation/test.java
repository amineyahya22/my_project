import java.util.Scanner;
public class test {
    public static void main(String[] args) {
        boolean res;
        int a = 5, b = 16;
        res = a<b ;
        System.out.println("a<b" + res);
        res = !(a<b);
        res = (a<b)&(a>b);
        System.out.println(res);
        res = a == b ;
        System.out.println(res);

    }
}
