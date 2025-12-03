import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("digite 2 numeros inteiros e um numero real: ");
        int numero1 = scan.nextInt();
        int numero2 = scan.nextInt();
        double numero3 = scan.nextDouble();

        float a = (numero1 * 2) + (numero2 / 2F);
        double b = (numero1 * 3) + numero3;
        double c = numero3 * numero3 * numero3;


        System.out.println("valor do A: " + a + "  valor do B:  " + b + "  valor do C: " + c);
    }
}
