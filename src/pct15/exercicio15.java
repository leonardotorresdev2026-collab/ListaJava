package pct15;

import java.util.Scanner;

public class exercicio15 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
		System.out.println("informe a temperatura");
        int num = receba.nextInt();
        if (num <15 ) {
            System.out.println("frio");
        } else if (num <25) {
            System.out.println("agradavel");
        } else if  (num >25) {
            System.out.println("quente");
        }

	}

}
	

