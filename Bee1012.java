import java.util.Scanner;
import java.util.Locale;

public class Bee1012 {

   public static void main(String[] args) {
      Locale.setDefault(Locale.US);

      Scanner scan = new Scanner(System.in);

      double A = scan.nextDouble();
      double B = scan.nextDouble();
      double C = scan.nextDouble();

      double trianguloRetangulo = (A * C) / 2;
      double circulo = 3.14159 * C * C;
      double trapezio = ((A + B) * C) / 2;
      double quadrado = B * B;
      double retangulo = A * B;

      System.out.printf("TRIANGULO: %.3f\n", trianguloRetangulo);
      System.out.printf("CIRCULO: %.3f\n", circulo);
      System.out.printf("TRAPEZIO: %.3f\n", trapezio);
      System.out.printf("QUADRADO: %.3f\n", quadrado);
      System.out.printf("RETANGULO: %.3f\n", retangulo);

      scan.close();

   }

}