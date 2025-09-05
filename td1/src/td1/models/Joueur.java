package td1.models;

import java.util.List;

public class Joueur {
	private String pseudo;
	private int score;
	private List<Salle> sallesTerminees;
	
	public Joueur(String pseudo, int score, List<Salle> sallesTerminees) {
		this.pseudo=pseudo;
		this.score=score;
		this.sallesTerminees=sallesTerminees;
	}
	
	public void ajouterSalleTerminee(Salle salles) {
		sallesTerminees.add(salles);
	}
	
	public void afficherStatistiques() {
		
	}
}
