import java.util.Scanner;
import java.util.Locale;

public class Bee1005 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner leitor = new Scanner(System.in);

      double A = leitor.nextDouble();
      double B = leitor.nextDouble();
      double MEDIA = (A * 3.5 + B * 7.5) / 11.0;

      System.out.printf("MEDIA = %.5f\n", MEDIA);
      leitor.close();
   }

}