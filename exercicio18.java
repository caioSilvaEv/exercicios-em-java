import java.util.Scanner;

public class exercicio18 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite p tamanho do arquivo: ");
        double mb = scan.nextDouble();

        System.out.println("digite a velocidade da sua internet: ");
        double mbps = scan.nextDouble();

        double bits = (mb * 1024 * 1024) * 8;
        double biTesS= (mbps * 1000000);

        double tempo = bits / biTesS;
        System.out.println("o tempo de download é de: " + tempo);

    }

}
