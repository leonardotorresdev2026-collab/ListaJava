package pct23;

import java.util.Scanner;

public class exercicio23 {

	public static void main(String[] args) {
	
		Scanner  receba = new Scanner(System.in);
		System.out.println("digite sua idade");
        int idade = receba.nextInt();
        if (idade >= 60 || idade < 10) {
            System.out.println("atendimento prioritario");
        } else {
            System.out.println("atendimento normal");
        }

	}

}
