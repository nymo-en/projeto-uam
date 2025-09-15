package model;

public class Evento {
	private String nome;
	private String endereço;
	private String categoria;
	private String horário;
	private String descrição;
	
	public Evento(String nome, String endereço, String categoria, String horário, String descrição) {
		this.nome = nome;
		this.endereço = endereço; 
		this.categoria = categoria;
		this.horário = horário;
		this.descrição = descrição;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereço() {
		return endereço;
	}

	public void setEndereço(String endereço) {
		this.endereço = endereço;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getHorário() {
		return horário;
	}

	public void setHorário(String horário) {
		this.horário = horário;
	}

	public String getDescrição() {
		return descrição;
	}

	public void setDescrição(String descrição) {
		this.descrição = descrição;
	}

	
}
