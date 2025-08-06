package Tratamento_de_excecao;

import java.util.Scanner;

public class exercicio_7 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		int a[] = new int[2];
		int b[] = new int[2];
		int c[] = new int[4];

		try {
			// Ler vetor a
			for (int i = 0; i < 2; i++) {
				System.out.print("Informe o " + (i + 1) + "º valor do vetor A: ");
				a[i] = ler.nextInt();
			}

			// Ler vetor b
			for (int i = 0; i < 2; i++) {
				System.out.print("Informe o " + (i + 1) + "º valor do vetor B: ");
				b[i] = ler.nextInt();
			}

			// Juntar vetores a e b em c
			for (int i = 0; i < 2; i++) {
				c[i] = a[i];
				c[i + 2] = b[i];
			}
		} catch (Exception error) {
			System.out.println("Informe apenas valores (números) inteiros");
			System.exit(0);
		}

		// Imprimir vetor c
		System.out.println("\nVetor C (junção de A e B):");
		for (int i = 0; i < 4; i++) {
			System.out.println((i + 1) + "º valor: " + c[i]);
		}

	}

}
