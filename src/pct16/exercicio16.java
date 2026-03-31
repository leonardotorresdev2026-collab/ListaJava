package pct16;

import java.util.Scanner;

public class exercicio16 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
         System.out.println("informe um numero");
        int num = receba.nextInt();
        if (num > 0) {
            System.out.println("É positivo");
            if (num > 50) {
                System.out.println("E e maior que 50");
               
            }
        }

	}

}
