package td1.models;

import java.util.List;

public class EscapeGame {
	private List<Salle> salles;
	private List<Joueur> joueurs;
	
	public EscapeGame() {
		this.salles=salles;
		this.joueurs=joueurs;
	}
	
	@Override // annotation
	public String toString() {
		// TODO Auto-generated method stub
		return getSalles();
	}
	
	public String[] getSalles() {
		return salles;
	}
	
	public void setSalles(String[] salles) {
		this.salles = salles;
	}
	
	public void ajouterSalle(String[] salles) {
		
	}
	
	public void demarrerPartieJoueur(String[] joueurs, String[] salles) {
		
	}
	
	public void afficherClassement() {
		
	}
}
