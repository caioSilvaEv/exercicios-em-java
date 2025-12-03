import java.util.Scanner;

public class exercicio17 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Qual o tamanho da área em metros quadrados?");
        double area = scan.nextDouble();

        double litrosNecessarios = area / 6;
        double litrosComFolga = litrosNecessarios * 1.1;
        int latas = (int) litrosComFolga / 18;
        double resto = litrosComFolga % 18;
        double galoes = Math.ceil(resto / 3.6);

        if (galoes > 3) {
            latas = latas + 1;
            galoes = 0;
        }

        double capacidadeLata = 18.0;
        double precoLata = 80.0;

        double latasApenas = Math.ceil(litrosComFolga / capacidadeLata);
        double precoTotal = latasApenas * precoLata;

        double capacidadeGalao = 3.6;
        double precoGalao = 25.0;

        double galoesApenas = Math.ceil(litrosComFolga / capacidadeGalao);
        double precoTotalGalao = galoesApenas * precoGalao;

        double precoFinalLatas = latas * 80;
        double precoFinalGaloes = galoes * 25;
        double precoTotalMix = precoFinalLatas + precoFinalGaloes;

        System.out.println("Você deve comprar " + (int)galoesApenas + " galões.");
        System.out.println("O preço total será: R$ " + precoTotalGalao);

        System.out.println("Você deve comprar " + (int)latasApenas + " latas.");
        System.out.println("O preço total será: R$ " + precoTotal );

        System.out.println("--- MELHOR ESCOLHA (MISTURA) ---");
        System.out.println("Comprar " + latas + " latas de 18L");
        System.out.println("Comprar " + (int)galoes + " galões de 3,6L");
        System.out.println("Preço Total: R$ " + precoTotalMix);


    }
}
