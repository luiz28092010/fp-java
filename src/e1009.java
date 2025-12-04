import java.io.IOException;
import java.util.Scanner;
 
public class e1009 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        String nome;
        double s=0, ven=0, sb=0;
        nome = scan.nextLine();
        s = scan.nextDouble();
        ven = scan.nextDouble();
        sb = s + (ven*0.15);
        System.out.printf("TOTAL = R$ %.2f%n", sb);
        
    }
}

