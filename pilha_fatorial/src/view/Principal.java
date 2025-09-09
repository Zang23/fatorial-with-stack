package view;

import java.util.Scanner;
import controller.FatController;

public class Principal {

	public static void main(String[] args) throws Exception {
		
		Scanner dados = new Scanner(System.in);
		FatController fc = new FatController();
		
		System.out.println("Digite um numero de 0 a 10");
		int valor = dados.nextInt();
		
		while(valor < 0 || valor > 10) {
			System.err.println("Insira um numero valido.");
			valor = dados.nextInt();
		}
		
		long fatorial = fc.fatorial(valor);
		
		System.out.println("O fatorial de: " + valor + " é: " + fatorial);
		
		dados.close();
		
	}

}
