package pct19;

import java.util.Scanner;

public class exercicio19 {

	public static void main(String[] args) {
		
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite sua nota");
        double nota = receba.nextDouble();
        if (nota >= 7) {
            System.out.println("Aprovado");
            if (nota > 9) {
                System.out.println("Excelente");
            }
        }

	}

}
