package td1.models;

import java.util.List;

public class Salle {
	private String nom;
	private List<Enigme> enigmes;
	private int tempsLimite;
	private boolean estTerminee;
	
	public void ajouterEnigme(Enigme enigme) {
		enigmes.add(enigme);
	}

	public boolean resoudreEnigme(int index, String reponse) {
		if(0 <= index && index < enigmes.size()) {
			return enigmes.get(index).resoudre(reponse);
		}
		return false;
	}
	
	public boolean estTerminee() {
		if(afficherEnigmesNonResolues()) {
			return false;
		}
		return true;
	}

	public void afficherEnigmesNonResolues() {
		
	}
	
	@Override // annotation
	public String toString() {
		// TODO Auto-generated method stub
		return getSalles();
	}
}
