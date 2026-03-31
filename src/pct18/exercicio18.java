package pct18;

import java.util.Scanner;

public class exercicio18 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite o primeiro numero");
		int num1=receba.nextInt();
		System.out.println("digite o segundo numero");
		int num2=receba.nextInt();
		
		
		if (num1 > num2) {
			System.out.println("o primeiro numero e maior");
		} else if (num1 <num2) {
			System.out.println("o segundo numero e maior");
		}
		}
}

