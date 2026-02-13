import java.util.Scanner;

public class Main
{
	public static void main(String[] args){
	    Scanner scanner = new Scanner(System.in);
	    
		System.out.print("Digite sua quantidade de pessoas na mesa: ");
		int pessoas = scanner.nextInt();
		double total = 120.50;
		double rateio = total / pessoas;
		
		
		System.out.print("O total do rateio foi: " + rateio + " para cada.");
		
	    
		
		

	
		
	}
}
