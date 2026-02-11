package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import entities.Trabalhador;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Quantos Trabalhadores serão registrados? ");
		int n = sc.nextInt();
		sc.nextLine();
		
		List<Trabalhador> list = new ArrayList<>();
		
		for (int i = 0; i < n; i++) {
			
			System.out.print("ID ");
			int iD = sc.nextInt();
			sc.nextLine();
			
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			
			System.out.print("Salário: ");
			double salario = sc.nextDouble();
			sc.nextLine();
			
			Trabalhador u = new Trabalhador(iD, nome, salario);
			
			list.add(u);
		}
		
		System.out.println("Qual o iD do funcionário que recebe aumento? ");
		int idDigitado = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Qual a porcentagem? ");
		double porcentagem = sc.nextDouble();
		
		boolean encontrado = false;

		for (Trabalhador t : list) {
			if (t.getiD() == idDigitado) {
				
			double salarioAtual = t.getSalario();
			double aumento = salarioAtual * porcentagem / 100;
			t.setSalario(salarioAtual + aumento);
			encontrado = true;
			break;

			}

		}
		
		if (!encontrado) {
		    System.out.println("ID não encontrado.");
		}
		
		for (Trabalhador t : list) {
			System.out.println(t);
		}
		
		
		
		
		
		sc.close();

	}

}
