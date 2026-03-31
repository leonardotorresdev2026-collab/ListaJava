package pct11;

import java.util.Scanner;

public class exercicio11 {

	public static void main(String[] args) {
	
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite um numero");
        int num = receba.nextInt();
        if (num < 10) {
            System.out.println("Pequeno");
        } else if (num <= 50) {
            System.out.println("Médio");
        } else {
            System.out.println("Grande");
        }

	}

}
