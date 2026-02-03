import java.util.Scanner;
import java.util.Locale;

public class Bee1010 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      scan.nextInt(); // Espaço da variável 'codigoItem1' no Beecrowd.
      int numeroItens1 = scan.nextInt();
      double valorUnitario1 = scan.nextDouble();
      double valorTotal1 = numeroItens1 * valorUnitario1;

      scan.nextInt(); // Espaço da variável 'codigoItem2' no Beecrowd.
      int numeroItens2 = scan.nextInt();
      double valorUnitario2 = scan.nextDouble();
      double valorTotal2 = numeroItens2 * valorUnitario2;

      double valorPagar = valorTotal1 + valorTotal2;

      System.out.printf("VALOR A PAGAR: R$ %.2f\n", valorPagar);

      scan.close();
   }

}