import java.io.IOException;
import java.util.Scanner;
 
public class e1038 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int p=0, q=0;
        double v=0, vt=0;
        p = scan.nextInt();
        q = scan.nextInt();
        if(p==1){
            v = 4.00;
        }else if(p==2){
            v = 4.50;
        }else if(p==3){
            v = 5.00;
        }else if(p==4){
            v = 2.00;
        }else if(p==5){
            v = 1.50;
        }
        vt = v * q;
        System.out.printf("Total: R$ %.2f%n", vt);
    }
}
