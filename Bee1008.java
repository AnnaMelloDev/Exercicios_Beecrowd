import java.util.Scanner;
import java.util.Locale;

public class Bee1008 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      int numeroFuncionario = scan.nextInt();
      int horasTrabalhadas = scan.nextInt();
      double valorHora = scan.nextDouble();

      double salarioFuncionario = horasTrabalhadas * valorHora;

      System.out.printf("NUMBER = %d\n", numeroFuncionario);
      System.out.printf("SALARY = U$ %.2f\n", salarioFuncionario);

      scan.close();

   }

}