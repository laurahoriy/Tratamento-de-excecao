package Tratamento_de_excecao;

import java.util.ArrayList;

public class exercicio_2 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();

		nomes.add("Alice");
		nomes.add("Bob");
		nomes.add("Charlie");

		try {
			System.out.println("Nomes: " + nomes.get(0));
		} catch (Exception error) {
			System.out.println("O valor não corresponde a nenhum nome");
		}
	}

}
