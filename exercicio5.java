import java.util.Scanner;

public class exercicio5 {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Coloque o numero do Metro: ");
		float metro = scan.nextFloat();
		
		float centimetros = metro * 100;
		
		System.out.println(metro + " Metros convertido em centimetros da " + centimetros + " Centimetros");
		
		
	}
}