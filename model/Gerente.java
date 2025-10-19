package br.edu.fatecpg.aula1710.model;

public class Gerente extends Colaborador implements IFuncionario{
	private boolean caixa = false;	
	
	public Gerente(String nome,int codigo) {
		super(nome,codigo);
		
	}
	
	@Override
	public String baterPonto() {
		
		return "Registro Realizado!";
	}
	public boolean isCaixa() {
		return caixa; 
	}
	
	public String fecharCaixa() {
		if(!this.isCaixa()) {
			this.caixa=true;
			return "Caixa Fechado!";
		}else {
			return "O caixa já está fechado!";
		}
	}
	
	public String abrirCaixa() {
		if(!this.isCaixa()) {
			this.caixa=false;
			return "Caixa Aberto!";
		}else {
			return "O caixa já está aberto!";
		}
	}
	
	
}
