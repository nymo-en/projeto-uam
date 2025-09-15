package model;

public class Main {

	public static void main(String[] args) {
		
		Evento Corrida = new Evento("Corrida", "Rua das Dores", "Atletico", "09:00", "corrida beneficente");
		Evento Sinfonia = new Evento("Sinfonia", "Avenida Soares", "Musical", "14:00", "show de músicas");
		Evento Degustação = new Evento("Degustação", "Rua Abelinhas", "Alimentação", "19:00", "comes e bebes");
		
		Usuario p1 = new Usuario("Mizael", "1234", 22, "Saúde");
		Usuario p2 = new Usuario("Yuri", "4567", 21, "Jozias do Norte");
		Usuario p3 = new Usuario("Haru", "8910", 25, "Presidentes");
		Usuario p4 = new Usuario("Rodrigo", "1112", 24, "Ranchinho");
		
		Eventos eventos1 = new Eventos(Corrida);
		eventos1.setData("15/09/2025");
		eventos1.adicionar(p1);
		eventos1.adicionar(p3);
		
		
		Eventos eventos2 = new Eventos(Sinfonia);
		eventos2.setData("16/09/2025");
		eventos2.adicionar(p2);
		eventos2.adicionar(p3);
		
		
		Eventos eventos3 = new Eventos(Degustação);
		eventos3.setData("17/09/2025");
		eventos3.adicionar(p1);
		eventos3.adicionar(p2);
		eventos3.adicionar(p3);
		eventos3.adicionar(p4);
		
		eventos3.remover("1112");
		
		
		

	}

	
}
