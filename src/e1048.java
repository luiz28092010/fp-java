import java.io.IOException;
import java.util.Scanner;

public class e1048 {
    public static void main(String[] args) throws Exception{
        Scanner input = new Scanner(System.in);
        float s=0;
        int p=0;
        s=input.nextFloat();
        if (s <= 400){
            p=15;
        }else if (s <= 800){
            p=12;
        }else if (s <= 1200){
            p=10;
        }else if (s <= 2000){
            p=7;
        }else{
            p=4;
        }

    System.out.println(String.format("Novo salario: %.2f", (s+(s*p/100))));
    System.out.println(String. format ("Reajuste ganho: %.2f", (s*p/100)));
    System.out.printf("Em percentual: %d %%\n", p);
        
    }
}