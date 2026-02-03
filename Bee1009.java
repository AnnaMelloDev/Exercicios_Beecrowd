import java.util.Scanner;
import java.util.Locale;

public class Bee1009 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      scan.next(); // Linha da variável 'nome' no Beecrowd.
      double salarioFixo = scan.nextDouble();
      double totalVendas = scan.nextDouble();

      double salarioFinal = salarioFixo + (totalVendas * 0.15);

      System.out.printf("TOTAL = R$ %.2f\n", salarioFinal);

      scan.close();
   }

}