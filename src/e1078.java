import java.io.IOException;
import java.util.Scanner;
 
public class e1078 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int n=0, m=0;
        n = scan.nextInt();
        for (int i=1;i<=10;i++){
            m = n * i;
            System.out.println(i + " x " + n + " = " + m);
        }
    }
}

