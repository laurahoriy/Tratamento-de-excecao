package Tratamento_de_excecao;

import java.util.Scanner;

public class exercicio_3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double x = 0;

		try {
			System.out.println("Digite uma nota: ");
			x = ler.nextDouble();
		} catch (Exception error) {
			System.out.println("Digite apenas números");
			System.exit(0);
		}
		
		
		if (x >= 6)
			System.out.println("Você está aprovado");

		else if (x < 6 && x > 4)
			System.out.println("Exame");

		else
			System.out.println("Reprovado");

	}

}
