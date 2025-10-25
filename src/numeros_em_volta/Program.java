package numeros_em_volta;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Informe a quantidade de linhas: ");
		int linhas = sc.nextInt();
		
		System.out.print("Informe a quantidade de colunas: ");
		int colunas = sc.nextInt();
		
		int m[][] = new int[linhas][colunas];
		
		System.out.println("Informe os valores: ");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Informe um numero para buscar na matriz: ");
		int n = sc.nextInt();
		
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (m[i][j] == n) {
					System.out.println("Posição: "+i+", "+j);
					
					if (j > 0) {
						System.out.println("Valor a esquerda: "+m[i][j-1]);
					}
					
					if (i > 0) {
						System.out.println("valor acima: "+m[i-1][j]);
					}
					
					if (j < m[i].length - 1) {
						System.out.println("Valor a direita: "+m[i][j+1]);
					}
					
					if (i < m.length - 1) {
						System.out.println("Valor abaixo: "+m[i+1][j]);
					}
					
				}
			}
		}
		
		
		sc.close();
	}

}
