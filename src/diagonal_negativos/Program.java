package diagonal_negativos;

import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.print("Informe o tamanho da matriz: ");
		int tamanho = sc.nextInt();
		
		int m[][] = new int[tamanho][tamanho];
		
		System.out.println("Informe os valores: ");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				m[i][j] = sc.nextInt();
			}
		}
		
		int negativos = 0;
		System.out.println("Diagonal principal: ");
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++) {
				if (i == j) {
					System.out.print(m[i][j]+" ");
				}
				if (m[i][j] < 0) {
					negativos++;
				}
			}
		}
		System.out.println();
		System.out.println("Numeros negativos na matriz: "+negativos);
		
		
		sc.close();
	}

}
