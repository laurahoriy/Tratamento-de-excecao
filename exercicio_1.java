package Tratamento_de_excecao;

import java.util.Scanner;

public class exercicio_1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int a = 0, b = 0;

		try {
			System.out.println("Informe o primeiro valor: ");
			a = ler.nextInt();
			System.out.println("Informe o segundo valor: ");
			b = ler.nextInt();
		} catch (Exception error) {
			System.out.println("Informe apenas valor do tipo inteiro!");
			System.exit(0);
		}

		System.out.println("Resultados");
		System.out.println("Soma: " + (a + b));
		System.out.println("Subtração: " + (a - b));
		System.out.println("Multiplicação: " + (a * b));
		try {
			System.out.println("Divisão inteira: " + (a % b));
			System.out.println("Divisão exata: " + (double) (a / b));
		} catch (Exception error) {
			System.out.println("Não existe divisão por zero");
		}

		ler.close();
	}

}
