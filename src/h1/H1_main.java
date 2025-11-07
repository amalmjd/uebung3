package h1;

public class H1_main {
	public static void main (String[] args) {
		
		double guthaben = -100;      // Startwert
		double monEingang = 200;     // monatlicher geldeingang
		int rating = -2;
		boolean warnhinweis;
		boolean negativ;
		
		// Anwendung Regeln
		
		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}
		
		if (guthaben > 0) {
			rating = rating + 3;
		}
		if (guthaben == 0) {
			rating = rating + 2;
		}
		if (guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)) {
			rating = rating + 1;
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
			rating = rating - 1;
		}
		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		} else { 
			warnhinweis = false;
		}
		
		// Ausgabe
		System.out.println("negativ: " + negativ);
		System.out.println("rating: " + rating);
		System.out.println("warnhinweis: " + warnhinweis);
		
	}

}
