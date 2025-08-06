package Tratamento_de_excecao;

import java.util.Scanner;

public class exercicio_5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero = 0;

		try {
			System.out.println("Escolha um número entre 1 a 3: ");
			numero = ler.nextInt();
		} catch (Exception error) {
			System.out.println("Digite apenas números inteiros!");
			System.exit(0);
		}

		switch (numero) {
		case 1:
			System.out.println("O número escolhido foi: 1.");
			break;

		case 2:
			System.out.println("O número escolhido foi: 2.");
			break;

		case 3:
			System.out.println("O número escolhido foi: 3.");
			break;

		default:

		}

		System.out.println("0 número escolhido é inválido! Digite um número entre 1 a 3.");

	}

}
