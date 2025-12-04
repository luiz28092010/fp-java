import java.io.IOException;
import java.util.Scanner;
 
public class e1143 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int num=0, q=0, c=0;
        num = scan.nextInt();
        for (int i=1;i<=num;i++){
            q = i * i;
            c = i * i * i;
            System.out.println(i + " " + q + " " + c);
        }
    }
}