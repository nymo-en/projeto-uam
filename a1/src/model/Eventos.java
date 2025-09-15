package model;

import java.util.ArrayList;

public class Eventos {
	private String data;
	private ArrayList<Usuario> usuarios;
	private Evento evento;
	
	public Eventos(Evento evento) {
		usuarios = new ArrayList<Usuario>();
		data = "";
		this.evento = evento;
	}
	
	public void adicionar(Usuario p) {
		usuarios.add(p);
		
	}
	
	public void adiconar(Usuario p) { 
		usuarios.add(p);
	}
	
	public void remover(String matricula) {
		for (int i=0; i<usuarios.size(); i++) {
			if (usuarios.get(i).getMatricula().equals(matricula)) {
				System.out.println(usuarios.get(i).getNome()+" participação cancelada");
				usuarios.remove(i);
			}
		}
		
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public ArrayList<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(ArrayList<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}
	
	
}
