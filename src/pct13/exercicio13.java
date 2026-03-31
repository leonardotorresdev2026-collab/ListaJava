package pct13;

import java.util.Scanner;

public class exercicio13 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
	
		System.out.println("digite sua nota");
        int num = receba.nextInt();
        if (num  >=7 ) {
            System.out.println("aprovado");
        } else if (num >=5 ) {
            System.out.println("recuperaçao");
        } else if  (num <5) {
            System.out.println("reprovado");
        }

	}

}
	

