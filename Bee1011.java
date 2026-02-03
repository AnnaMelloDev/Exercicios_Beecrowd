import java.util.Scanner;
import java.util.Locale;

public class Bee1011 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      double raio = scan.nextDouble();
      double pi = 3.14159;

      double volume = (4 / 3.0) * pi * raio * raio * raio;

      System.out.printf("VOLUME = %.3f\n", volume);

      scan.close();

   }

}