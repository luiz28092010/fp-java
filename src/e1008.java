import java.io.IOException;
import java.util.Scanner;
 
public class e1008 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int n=0, h=0;
        double sp=0, sal=0;
        n = scan.nextInt();
        h = scan.nextInt();
        sp = scan.nextDouble();
        sal = sp * h;
        System.out.println("NUMBER = "+ n);
        System.out.printf("SALARY = U$ %.2f%n", sal);
        
    }
}

