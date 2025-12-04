import java.io.IOException;
import java.util.Scanner;
 
public class e1035 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int a=0, b=0, c=0, d=0;
        a = scan.nextInt();
        b = scan.nextInt();
        c = scan.nextInt();
        d = scan.nextInt();
        if ((b > c) && (d > a) && ((c + d) > (a + b)) && ((c > 0) && (d > 0)) && (a%2==0)) {
            System.out.println("Valores aceitos");
        }else {
        System.out.println("Valores nao aceitos");
        }
    }
}


