public class e1002 {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
       
        final double PI = 3.14159;
        
        
        double raio = scanner.nextDouble();
        
        
        double area = PI * raio * raio;
        
       
        System.out.printf("A=%.4f\n", area);
        
        scanner.close();
    }
}
