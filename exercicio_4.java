package Tratamento_de_excecao;

import java.util.Scanner;

public class exercicio_4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		double v1 = 0, v2 = 0, v3 = 0;

		try {
			System.out.print("Informe o valor 1: ");
			v1 = ler.nextDouble();
			System.out.print("Informe o valor 2: ");
			v2 = ler.nextDouble();
			System.out.print("Informe o valor 3: ");
			v3 = ler.nextDouble();
		} catch (Exception error) {
			System.out.println("Informe apenas números! ");
			System.exit(0);
		}

		if (v1 == v2 && v1 == v3)
			System.out.print(" Todos Iguais");

		else if (v1 > v2 && v1 > v3)
			System.out.print(" 0 1° Valor é o maior " + v1);

		else if (v2 > v3)
			System.out.print(" 0 2º Valor é o Maior " + v2);

		else
			System.out.print(" 0 3° Valor é o Maior " + v3);

		ler.close();

	}

}
