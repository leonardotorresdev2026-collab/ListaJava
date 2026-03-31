package pct22;

import java.util.Scanner;

public class exercicio22 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite a sua nota");
        double nota = receba.nextDouble();
        int passou = receba.nextInt();
        if (nota >= 6 && passou >= 75) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

	}

}
