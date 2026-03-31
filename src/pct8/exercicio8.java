package pct8;

import java.util.Scanner;

public class exercicio8 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
		System.out.println("Digite um número:");
        int n1 = receba.nextInt();
        if (n1 >= 0) {
            System.out.println("Positivo");
        } else {
            System.out.println("Negativo");
        }
	}
}
  

	


