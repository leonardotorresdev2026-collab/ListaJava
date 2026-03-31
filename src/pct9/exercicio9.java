package pct9;

import java.util.Scanner;

public class exercicio9 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
        int a = receba.nextInt();
        int b = receba.nextInt();
        if (a > b) {
            System.out.println("Maior: " + a);
        } else {
            System.out.println("Maior: " + b);
        }

	}

}
