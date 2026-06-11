package main;

public class EsercizioPanca extends Esercizio {
	int inclinazione;

	public EsercizioPanca(String nome, int peso, int inclinazione) {
		super(nome, peso);
		this.inclinazione = inclinazione;
	}
	
	
	@Override
	public String toString() {
		return nome + " " + peso + " " + inclinazione;

	}
}
