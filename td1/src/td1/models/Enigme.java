package td1.models;

public class Enigme {
	private String titre;
	private String description;
	private String codeSolution;
	private boolean estResolue;
	
	public Enigme(String titre, String description, String codeSolution) {
		this.titre = titre;
		this.description = description;
		this.codeSolution = codeSolution;
		this.estResolue = false;
	}
	
	public boolean resoudre(String tentative) {
		if(codeSolution.equalsIgnoreCase(tentative)) {
			estResolue = true;
		}
		return estResolue;
	}

	@Override // annotation
	public String toString() {
		// TODO Auto-generated method stub
		return titre + " :" + description + (estResolue ? "résolu" : "à résoudre");
	}
}
