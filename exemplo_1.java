package Tratamento_de_excecao;

import java.util.Scanner;

public class exemplo_1 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner leia = new Scanner(System.in);
		a = 10;
		System.out.println("Digite um número: ");
		b = leia.nextInt();
		try {
			c = a / b;
			System.out.println("Valor de C: " + c);
		} catch (Exception erro) {
			System.out.println("Não existe divisão por zero");
		}

	}
}