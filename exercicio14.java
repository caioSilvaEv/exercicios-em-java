import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o peso do peixe: ");
        double peso = scan.nextDouble();

        int pesoMaximo = 50;

        if (peso > pesoMaximo){
            peso = peso -  pesoMaximo;
            peso = peso * 4;
            System.out.println("o valor da sua multa é: " + peso);
        }else{
            System.out.println("seu peixe não excede o peso maximo.");
        }
    }
}

