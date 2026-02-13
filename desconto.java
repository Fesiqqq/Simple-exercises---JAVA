import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);


		System.out.print("Digite o produto: ");
		String produto = scanner.nextLine();

		System.out.print("Digite seu preço: ");
		int preco = scanner.nextInt();

		System.out.print("Digite o desconto presente no cupom: ");
		int desconto = scanner.nextInt();

		int decrescimo = preco * desconto / 100;
		int precoFinal = preco - decrescimo;

		System.out.print("O valor do desconto foi de: " + "R$" + decrescimo + " e o preço final do " + produto + " foi: " + "R$" + precoFinal);



	}
}
