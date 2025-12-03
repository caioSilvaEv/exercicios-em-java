import  java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Qual o tamanho da área em metros quadrados?");
        double area = scan.nextDouble();

        double litrosNecessarios = area / 3;
        double capacidadeLata = 18.0;
        double precoLata = 80.0;
        double quantidadeLatas = (litrosNecessarios / capacidadeLata);
        double precoTotal = quantidadeLatas * precoLata;

        System.out.println("Você deve comprar " + (int)quantidadeLatas + " latas.");
        System.out.println("O preço total será: R$ " + precoTotal);

    }
}
