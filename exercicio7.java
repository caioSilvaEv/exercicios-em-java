
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("diga o numero de 1 lado do quadrado: ");

        double lado = scan.nextFloat();

        double area = lado*lado *2;
        System.out.println("o dobro da area do quadrado é: " + area);
    }
}
