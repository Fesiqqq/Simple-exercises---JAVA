import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);


		System.out.print("Digite o nome do jogador: ");
		String nome = scanner.nextLine();
		
		System.out.print("Digite o número de abates na partida 1: ");
		int partida1 = scanner.nextInt();
		System.out.print("Digite o número de abates na partida 2: ");
		int partida2 = scanner.nextInt();
		System.out.print("Digite o número de abates na partida 3: ");
		int partida3 = scanner.nextInt();
		
		int kills = (partida1 + partida2 + partida3) / 3;
		System.out.print("A média de Kill do " + nome + " foi: " + kills);

		
	}
}
