package br.edu.fatecpg.aula1710.model;

public class Carro extends Veiculo{
	
	private boolean ac;
	private double portaMala;
	
	public Carro(String marca, String modelo, double tanque, int ano, boolean novo, boolean ac, double portaMala) {
		super(marca,modelo,tanque,ano,novo); //encaminha os parametros pra dentro da classe veiculo
		this.ac = ac;
		this.portaMala = portaMala;
	}

	public boolean isAc() {
		return ac;
	}

	public void setAc(boolean ac) {
		this.ac = ac;
	}

	public double getPortaMala() {
		return portaMala;
	}

	public void setPortaMala(double portaMala) {
		this.portaMala = portaMala;
	}
	
	public String estacionar() {
		return "Estacionado!";
	}
	
}
