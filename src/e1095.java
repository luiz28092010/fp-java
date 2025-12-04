import java.io.IOException;
import java.util.Scanner;
 
public class e1095 {
 
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        int i=1, j=60;
        while (j>=0) {
            System.out.printf("I=%d J=%d%n", i, j);
            i += 3;
            j -= 5;
        } 
    }
}

