package pct21;

import java.util.Scanner;

public class exercicio21 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
        System.out.println("digite sua idade, para saber se ira conseguir tirar caarteira de motorista");
        int idade = receba.nextInt();
        if (idade >= 18 && idade < 70) {
            System.out.println("pode tirar carteira");
        } else {
            System.out.println("nao pode tirar carteira");
        }

	}

}
