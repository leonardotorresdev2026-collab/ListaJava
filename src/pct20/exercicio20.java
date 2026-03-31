package pct20;

import java.util.Scanner;

public class exercicio20 {

	public static void main(String[] args) {

		Scanner  receba = new Scanner(System.in);
		System.out.println("digite sua idade");
        int idade = receba.nextInt();
        if (idade >= 18) {
            System.out.println("Maior de idade");
            if (idade >= 65) {
                System.out.println("Pode se aposentar");
            }
        }


	}

}
