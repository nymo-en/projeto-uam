package model;

public class Usuario {
	private String nome;
	private String matricula;
	private int idade;
	private String cidade;
	
	
	public Usuario (String nome, String matricula, int idade, String cidade) {
		this.nome = nome;
		this.matricula = matricula;
		this.idade = idade;
		this.cidade = cidade;
		
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getMatricula() {
		return matricula;
	}


	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}


	public int getIdade() {
		return idade;
	}


	public void setIdade(int idade) {
		this.idade = idade;
	}


	public String getCidade() {
		return cidade;
	}


	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	

}
