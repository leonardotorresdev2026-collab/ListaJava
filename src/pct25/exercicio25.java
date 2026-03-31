package pct25;

import java.util.Scanner;

public class exercicio25 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
        System.out.println("digite um numero");
        int num = receba.nextInt();
        if (num != 0) {
            System.out.println("Número diferente de zero");
        } else {
            System.out.println("Número igual a zero");
        }
    }
}

