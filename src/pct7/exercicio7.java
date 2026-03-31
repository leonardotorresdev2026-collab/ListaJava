package pct7;

import java.util.Scanner;

public class exercicio7 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
         
		int idade;
		System.out.println("digite sua idade");
		idade=receba.nextInt();
        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

	} 
}

		
		
		