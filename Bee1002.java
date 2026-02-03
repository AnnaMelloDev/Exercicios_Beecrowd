import java.util.Scanner;
import java.util.Locale;

public class Bee1002 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      double pi = 3.14159;
      double raio = scan.nextDouble();
      double area = pi * raio * raio;

      System.out.printf("A=%.4f\n", area);
      scan.close();

   }

}