import java.util.Scanner;

public class exercicio6{
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite o valor do Raio do circulo: ");
		float raio = scan.nextFloat();
		
		float area = raio * 3.14F;
		System.out.println("a area do circulo é: " + area);
		
		
		
	}
}