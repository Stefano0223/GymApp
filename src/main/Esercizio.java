// Model o JavaBean o POJO o DTO
package main;


public class Esercizio {

	protected String nome;
	protected int peso;
	
	public Esercizio(String nome) {
		this.nome = nome;
	}

	public Esercizio(String nome, int peso) {
		this(nome);		
		this.peso = peso;
	}

	public String getNome() {
		return nome;
	}


	public int getPeso() {
		return peso;
	}


	@Override
	public String toString() {
		super.toString();
		return nome + " " + peso;

	}
}
