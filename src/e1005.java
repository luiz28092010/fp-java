import java.io.IOException;
import java.util.Scanner;
 
public class e1005 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        double l=0, u=0, med=0;
        l = scan.nextDouble();
        u = scan.nextDouble();
        med = ((l*3.5)+(u*7.5))/11;
        System.out.printf("MEDIA = %.5f%n", med);
    }
}
