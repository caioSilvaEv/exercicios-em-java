
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("digite a temperatura do celsius:");
        double celsius = scan.nextDouble();

        double fahren = celsius  *  (9.0 / 5.0) + 32;
        System.out.println(celsius + "celcius em fahrenheit é: " + fahren + "Fahren");
        }
    }

