import java.util.Scanner;

public class Main
{
	public static void main(String[] args){
	    Scanner scanner = new Scanner(System.in);
	    
		System.out.print("Digite sua quantidade de poções de cura: ");
		int pocoes = scanner.nextInt();
		
	    System.out.print("Digite sua quantidade de barras de ouro: ");
	    int ouro = scanner.nextInt();
	    
	    System.out.print("Digite sua quantidade de armaduras reservas: ");
	    int armadura = scanner.nextInt();
	    
	    int capacidade = 100;
	    int pesototal = pocoes * 2 + ouro * 5 + armadura * 10;
	    int restante = capacidade - pesototal;
	    
	    System.out.print("A mochila está pesando: " + pesototal+ "kg" + " e ainda cabe mais: " + restante+ "kg");
	    
		
		

	
		
	}
}
