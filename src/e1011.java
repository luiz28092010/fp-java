import java.io.IOException;
import java.util.Scanner;
 
public class e1011 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        double v=0, r=0;
        r = scan.nextDouble();
        v = (4.0/3.0) * 3.14159 * (r * r * r);
        System.out.printf("VOLUME = %.3f%n", v);
    }
}

