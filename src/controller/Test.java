package controller;

import model.ListaDupla;

public class Test {
	public Test() {
		super();
	}

	public void exec() {
		try {
			// Teste 1: Lista vazia
			System.out.println("=== TESTE 1 - Lista Vazia ===");
			ListaDupla<String> lista1 = new ListaDupla<>();
			lista1.printCres();
			lista1.printDecr();
			System.out.println("Total: " + lista1.getTotal());
			System.out.println();

			// Teste 2: Inserção única
			System.out.println("=== TESTE 2 - Primeira Inserção ===");
			lista1.insert("banana");
			lista1.printCres();
			lista1.printDecr();
			System.out.println("Total: " + lista1.getTotal());
			System.out.println();

			// Teste 3: Inserção antes do primeiro
			System.out.println("=== TESTE 3 - Inserção no Início ===");
			lista1.insert("abacaxi");
			lista1.printCres();
			lista1.printDecr();
			System.out.println("Total: " + lista1.getTotal());
			System.out.println();

			// Teste 4: Inserção no final
			System.out.println("=== TESTE 4 - Inserção no Final ===");
			lista1.insert("uva");
			lista1.printCres();
			lista1.printDecr();
			System.out.println("Total: " + lista1.getTotal());
			System.out.println();

			// Teste 5: Inserção no meio
			System.out.println("=== TESTE 5 - Inserção no Meio ===");
			lista1.insert("laranja");
			lista1.printCres();
			lista1.printDecr();
			System.out.println("Total: " + lista1.getTotal());
			System.out.println();

			// Teste 6: Múltiplas inserções
			System.out.println("=== TESTE 6 - Múltiplas Inserções ===");
			ListaDupla<String> lista2 = new ListaDupla<>();
			String[] frutas = { "manga", "abacate", "caju", "morango", "kiwi" };

			for (String fruta : frutas) {
				lista2.insert(fruta);
				System.out.println("Inserido: " + fruta);
			}

			lista2.printCres();
			lista2.printDecr();
			System.out.println("Total: " + lista2.getTotal());
			System.out.println();

			// Teste 7: Elementos com letras maiúsculas (teste de ordenação)
			System.out.println("=== TESTE 7 - Letras Maiúsculas/Minúsculas ===");
			ListaDupla<String> lista3 = new ListaDupla<>();
			lista3.insert("Banana");
			lista3.insert("abacaxi");
			lista3.insert("Uva");
			lista3.insert("laranja");

			lista3.printCres();
			System.out.println("Total: " + lista3.getTotal());
			System.out.println();

			// Teste 8: Elementos iguais
			System.out.println("=== TESTE 8 - Elementos Iguais ===");
			ListaDupla<String> lista4 = new ListaDupla<>();
			lista4.insert("banana");
			lista4.insert("banana");
			lista4.insert("abacaxi");
			lista4.insert("banana");

			lista4.printCres();
			System.out.println("Total: " + lista4.getTotal());
			System.out.println();

			// Teste 9: Verificação da ordenação
			System.out.println("=== TESTE 9 - Verificação da Ordenação ===");
			ListaDupla<String> lista5 = new ListaDupla<>();
			String[] palavras = { "zebra", "gato", "cachorro", "abelha", "elefante" };

			for (String palavra : palavras) {
				lista5.insert(palavra);
			}

			System.out.println("Ordenação crescente (alfabética):");
			lista5.printCres();
			System.out.println();

			System.out.println("Ordenação decrescente:");
			lista5.printDecr();
			System.out.println();

			// Teste 10: Métodos get() e manipulação por índice
			System.out.println("=== TESTE 10 - Acesso por Índice ===");
			try {
				System.out.println("Primeiro elemento: " + lista5.get(0));
				System.out.println("Último elemento: " + lista5.get(lista5.getTotal() - 1));
				System.out.println("Elemento do meio: " + lista5.get(2));
			} catch (Exception e) {
				System.out.println("Erro: " + e.getMessage());
			}

		} catch (Exception e) {
			System.out.println("Erro durante os testes: " + e.getMessage());
			e.printStackTrace();
		}
	}
}