/* Fazer um programa para ler dois números inteiros M e N, e depois ler uma matriz de M linhas por N colunas 
 * contendo números inteiros, podendo haver repetições. Em seguida, ler um número inteiro X que pertence à matriz. 
 * Para cada ocorrência de X, mostrar os valores à esquerda, acima, à direita e abaixo de X, quando houver.
 */

package s10e111;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		int linhasMatriz, colunasMatriz, valorBusca;
		
		System.out.println("Digite a quantidade de linhas e de colunas da matriz:");
		linhasMatriz = scanner.nextInt();
		colunasMatriz = scanner.nextInt();
		
		int[][] matrizValores = new int[linhasMatriz][colunasMatriz];
		
		//popular matriz de acordo com os números de linhas e colunas inseridos
		for (int linhaAtual=0; linhaAtual<linhasMatriz; linhaAtual++) {
			for (int colunaAtual=0; colunaAtual<colunasMatriz; colunaAtual++) {
				System.out.println("Próximo valor da matriz:");
				matrizValores[linhaAtual][colunaAtual] = scanner.nextInt();
			}
		}
				
		System.out.println("Digite o número de busca:");
		valorBusca = scanner.nextInt();
		
		//Se o valor for encontrado na matriz, mostrar valores à esquerda, direita, acima e abaixo do encontrado
		for (int linhaAtual=0; linhaAtual<linhasMatriz; linhaAtual++) {
			for (int colunaAtual=0; colunaAtual<colunasMatriz; colunaAtual++) {
				if (matrizValores[linhaAtual][colunaAtual] == valorBusca) {
					if (colunaAtual > 0) {System.out.println("Valor à esquerda de " + valorBusca + ": " + matrizValores[linhaAtual][colunaAtual-1]);}
					if (linhaAtual > 0) {System.out.println("Valor acima de " + valorBusca + ": " + matrizValores[linhaAtual-1][colunaAtual]);}
					if (colunaAtual < colunasMatriz) {System.out.println("Valor à direita de " + valorBusca + ": " + matrizValores[linhaAtual][colunaAtual+1]);}
					if (linhaAtual < linhasMatriz) {System.out.println("Valor abaixo de " + valorBusca + ": " + matrizValores[linhaAtual+1][colunaAtual]);}
				}
			}
		}
		
		scanner.close();
	}

}
