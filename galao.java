import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);


		System.out.print("Digite a capacidade do reservatório de água: ");
		int reservatorio = scanner.nextInt();
		
		System.out.print("Digite a quantidade de galões consumidos: ");
		int galoes = scanner.nextInt();
		
		double volumeGalao = galoes * 3.78;
		double restante = reservatorio - volumeGalao;
		
		System.out.print("Você consumiu: " + volumeGalao + "L" + " ainda restam: " + restante + "L" );
		
		
		
		
		
		
	}
}
