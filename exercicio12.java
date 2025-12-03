import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite sua altura: ");
        double altura = scan.nextDouble();

        double peso =  (72.7 * altura) - 58;
        System.out.println("seu peso ideal é: " + peso);

    }
}
