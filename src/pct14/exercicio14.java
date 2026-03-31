package pct14;

import java.util.Scanner;

public class exercicio14 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		

        int num1 = receba.nextInt();
        if (num1 < 0) {
            System.out.println("Negativo");
        } else if (num1 == 0) {
            System.out.println("Zero");
        } else {
            System.out.println("Positivo");
        }

	}

}
