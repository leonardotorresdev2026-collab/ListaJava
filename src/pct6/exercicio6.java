package pct6;

import java.util.Scanner;

public class exercicio6 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
        int n = receba.nextInt();


        if (n % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
        


	}
}
