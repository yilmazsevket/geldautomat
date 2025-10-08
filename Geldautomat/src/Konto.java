/*
*	aktualisiert am: 03.06.21
*	Aenderungen:
*		- Einfuegen des Kommentarkopfes
*		- Ersaetzen aller Umlaute durch ae, ue und oe
*	Version: 2
*	Synopse: 
*	Die Konto Klasse und das dazugehoerige Konto Objekt dienen dazu die Daten, wie die Kontonummer, Kontostaende und die Pin, 
*	von Nutzern des Systems abzuspeichern, zu Verwalten und zu bearbeiten.
*	
*/


public class Konto {           	
	private int kontoNummer; 		
	private int pin; 				
	private double verfuegbaresGuthaben; 
	private double gesamtSaldo; 	 
	private int admin;				
	private String nutzername;  		
									
	/*Konstruktor des Konto Objekts. Die Variablen werden uebergeben und mittels der weiter unten angegebenen settermethoden den 
	 * Privaten Varaiblen zugewiesen
	 * [Bemerkung: ist Admin sollte eventuell durch einen Boolean ersetzt werden, oder au�erhalb des Objekt, z.B. in eine Arraylist
	 * abgespeichert werden, da es fuer die meisten Konto Objekte 0 bzw. false seien wird und so oft totes Gewicht ist].*/
	public Konto(String nutzerName, int dieKontoNummer, int diePin, double dasVerfuegbareGuthaben,
			double derGesamtsaldo, int istAdmin) {
		setNutzername(nutzerName);      
		setKontoNummer(dieKontoNummer);
		setPin(diePin);
		setVerfuegbaresGuthaben(dasVerfuegbareGuthaben);
		setGesamtSaldo(derGesamtsaldo);
		setAdmin(istAdmin);
	} 
	
	//ueberprueft, ob die uebergebene Nutzer pin mit der des aufrufenden Konto Objekts uebereinstimmt und liefert true, wenn dem so ist
	public boolean ueberpruefungPIN(int nutzerPIN) {
		if (nutzerPIN == this.getPin())	
			return true;
		else							
			return false;
	} 

	//Betrag (double) der Abzubuchenden Summe vom Verfuegbaren Kontobetrag und von Saldo Betrag abziehen.
	public void abbuchung(double betrag) {
		setVerfuegbaresGuthaben(getVerfuegbaresGuthaben() - betrag); 
		setGesamtSaldo(getGesamtSaldo() - betrag); 
	} 

	//Betrag (double) einer Gutschrift auf Saldobetrag addieren
	public void gutschrift(double betrag) {
		setGesamtSaldo(getGesamtSaldo() + betrag); 
	} 
	
	
	
	//Alles Folgende: getter und setter fuer die Konto-Bezogenen Variablen
	
	public double getVerfuegbaresGuthaben() {
		return verfuegbaresGuthaben;
	} 

	
	public double getGesamtSaldo() {
		return gesamtSaldo;
	} 

	
	public int getKontoNummer() {
		return kontoNummer;
	} 
	
	
	public int getIstAdmin() {
		return getAdmin();
	}

	
	public int GetPin() {
		return getPin();
	} 

	
	public String getNutzername() {
		return nutzername;
	}

	
	public void setNutzername(String nutzername) {
		this.nutzername = nutzername;
	}
	
	
	public void setKontoNummer(int kontoNummer) {
		this.kontoNummer = kontoNummer;
	}
	
	
	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	
	public void setVerfuegbaresGuthaben(double verfuegbaresGuthaben) {
		this.verfuegbaresGuthaben = verfuegbaresGuthaben;
	}

	
	public void setGesamtSaldo(double gesamtSaldo) {
		this.gesamtSaldo = gesamtSaldo;
	}
	
	
	public int getAdmin() {
		return admin;
	}

	
	public void setAdmin(int admin) {
		this.admin = admin;
	}
}

/**************************************************************************
 * (C) Copyright 1992-2014 by Deitel & Associates, Inc. and * Pearson Education,
 * Inc. All Rights Reserved. * * DISCLAIMER: The authors and publisher of this
 * book have used their * best efforts in preparing the book. These efforts
 * include the * development, research, and testing of the theories and programs
 * * to determine their effectiveness. The authors and publisher make * no
 * warranty of any kind, expressed or implied, with regard to these * programs
 * or to the documentation contained in these books. The authors * and publisher
 * shall not be liable in any event for incidental or * consequential damages in
 * connection with, or arising out of, the * furnishing, performance, or use of
 * these programs. *
 *************************************************************************/