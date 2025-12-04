import java.io.IOException;
import java.util.Scanner;
 
public class e1006 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        double a=0, b=0, c=0, med=0;
        a = scan.nextDouble();
        b = scan.nextDouble();
        c = scan.nextDouble();
        a = a * 2;
        b = b * 3;
        c = c * 5;
        med = (a + b + c)/10;
        System.out.printf("MEDIA = %.1f%n", med);
        scan.close();
    }
}


