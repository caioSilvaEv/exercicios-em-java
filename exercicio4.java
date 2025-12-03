import java.util.Scanner;

public class exercicio4 {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("coloque a nota do primeiro bimestre:    ");
		float nota1 = scan.nextFloat();
		
		System.out.println("coloque a nota do segundo bimestre:    ");
		float nota2 = scan.nextFloat();
		
		System.out.println("coloque a nota do terceiro bimestre:    ");
		float nota3 = scan.nextFloat();
		
		System.out.println("coloque a nota do quarto bimestre:    ");
		float nota4 = scan.nextFloat();
		
		float resultado = nota1 + nota2 + nota3 + nota4;
		float media = resultado  / 4;
		
		System.out.println("a sua media e:    "  + media);
		
		
		
	}
}