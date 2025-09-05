package td1.prog;

import java.util.Scanner;
import td1.models.Enigme;

public class Prog {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Enigme c = new Enigme("Enigme 1", "Quelle est la coumeur du cheval blanc d'Henri IV ?", "blanc");
		Scanner s = new Scanner(System.in);
		System.out.println(c);
		c.resoudre("noir");
		System.out.println(c);
		c.resoudre("blanc");
		System.out.println(c);
		if (c.resoudre("blanc")) {
			System.out.println("Il est bien blanc !");
		}
	}
}
