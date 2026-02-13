import java.util.Scanner;

public class Main
{
	public static void main(String[] args){
	    Scanner scanner = new Scanner(System.in);
	    
		System.out.print("Digite sua quantidade de horas de sono: ");
		int sono = scanner.nextInt();
		
		System.out.print("Digite sua quantidade de cafés tomados: ");
		int cafe = scanner.nextInt();
		
		int pontos = sono * 10 + cafe * 15;
		
		System.out.print(pontos);
	
		
	}
}
