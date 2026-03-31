package pct17;

import java.util.Scanner;

public class exercicio17 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
		 System.out.println("informe sua idade ");
	        int num = receba.nextInt();
	        if (num >= 18) {	            
	            if (num > 60) {
	                System.out.println("E é maior de idade e com mais de 60 anos.");	               
	            }else {
	            	System.out.println("É maior de idade mas menor que 60 anos.");
	            }
	        }else {
	        	System.out.println("É menor de idade pois tem menos que 18 anos.");
	        }

		}

	

	}

