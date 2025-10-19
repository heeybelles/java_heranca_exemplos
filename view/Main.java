package br.edu.fatecpg.aula1710.view;
import br.edu.fatecpg.aula1710.model.*;


public class Main {

	public static void main(String[] args) {
		/*Veiculo veiculo = new Veiculo("Fiat", "Moby", 50, 2024, false);
		
		Carro carro = new Carro("Renault", "Logan", 54,2020, false, true, 200);
		
		System.out.println(veiculo.abastecer(52));
		System.out.println(veiculo.abastecer(70));
		System.out.println(carro.estacionar());
		
		*/
		
		Gerente ger = new Gerente("Ale", 10);
		System.out.println(ger.abrirCaixa());
		System.out.println(ger.baterPonto());
	}

}
