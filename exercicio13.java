import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("digie sua altura e seu sexo: ");
        double altura = scan.nextDouble();
        String sexo = scan.next();

        double pesoIdeal = 0;

        if (sexo.equalsIgnoreCase("mulher")){
             pesoIdeal = (62.1 * altura) - 44.7;
        } else{
            if (sexo.equalsIgnoreCase("homem")){
             pesoIdeal = (72.7 * altura) - 58;
        }
    }
        System.out.println("digite seu peso atual: ");
        double peso = scan.nextDouble();

        if (peso < pesoIdeal ){
            System.out.println("voce está a baixo do peso ideal");
        }else if ( peso > pesoIdeal){
            System.out.println("voce está a cima do peso ideal ");
        } else if (peso == pesoIdeal) {
            System.out.println("voce está no peso ideal ");
        }

    }
}
