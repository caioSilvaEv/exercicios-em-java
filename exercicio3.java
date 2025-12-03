import java.util.Scanner;

public class exercicio3{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
       System.out.println("por favor, escolha o primeiro numero:    ");
       int numero1 = scan.nextInt();
       
       System.out.println("por favor, adicione o segundo numero: ");
       int numero2 = scan.nextInt();
       
       int resultado = numero1 + numero2;

      System.out.println("a soma dos numeros é: " + resultado);
      
     }
     } 