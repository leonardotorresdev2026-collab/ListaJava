package pct24;

import java.util.Scanner;

public class exercicio24 {

	public static void main(String[] args) {
		
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite um numero para ver se ele e especial ou comum");
        int num = receba.nextInt();
        if (num == 10 || num == 20) {
            System.out.println("numero especial");
        } else {
            System.out.println("numero comum");
        }

	}

}
