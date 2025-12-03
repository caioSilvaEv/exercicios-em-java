
import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o graus do fahrenheit: ");
        double fahren = scan.nextDouble();

        double celsius = (fahren - 32) * (5.0/ 9.0);
        System.out.println(fahren + "Fahrenheit em celsius é: " + celsius);

    }
}
