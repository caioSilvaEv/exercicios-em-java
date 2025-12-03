
import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite quanto voce recebe por mês");
        double salario = scan.nextDouble();

        System.out.println("digite quanto voce trabalha por mes");
        Double horas = scan.nextDouble();

        double salarioTotal = salario * horas;

        System.out.println("voce recebe " + salarioTotal + "por mês");

    }
}
