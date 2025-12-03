import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite quanto voce recebe por hora");
        double salario = scan.nextDouble();

        System.out.println("digite quantas horas voce trabalha por mes");
        Double horas = scan.nextDouble();

        salario = salario * horas;

        double sindicato = (salario * 5) / 100;
        double renda = (salario * 11) / 100;
        double inssT = (salario * 8) / 100;

       double desconto = renda + sindicato + inssT;
      double salarioLiquido = salario - desconto;

        System.out.println("voce recebe de salario bruto " + salario);
        System.out.println("voce pagou " + renda + " de imposto de renda");
        System.out.println("voce pagou " + inssT + " pro inss");
        System.out.println("voce pagou " + sindicato + " pro sindicato");
        System.out.println("seu salario liquido é:  " + salarioLiquido);








    }
}
