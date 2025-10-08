/*
*	aktualisiert am: 03.06.21
*	Aenderungen:
*		- Einfuegen des Kommentarkopfes
*		- Ersaetzen aller Umlaute durch ae, ue und oe
*		- Genaueres Ausvormulieren einzelner Methoden
*		- einige Verbesserungsvorschlaege eingefuegt
*	Version: 2
*	Synopse:
*	Die Klasse Geldautomat bildet die Basis und Zentrale Verwaltungsinstanz fuer den Programmfluss des Systems. 
*	Hier werden nicht nur die Instanzen zur Kontrolle der einzelnen Komponenten des Systems, wie etwa Bildschirm und
*	Datenbank angelegt, sondern auch ein Gro�teil der Actionlistener erstellt.
*	
*/
import java.awt.BorderLayout; 
import java.awt.Button;       
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame; 


public class Geldautomat {
	private boolean nutzerAuthentifiziert; 
	private int aktuelleKontoNummer; 
	private Bildschirm bildschirm; 
	private Tastenfeld tastenfeld; 
	private Geldausgabeeinheit geldausgabeeinheit; 
	private Einzahlungsschlitz einzahlungsschlitz; 
	private Datenbank datenbank; 
	private int AdminCheck;  
	private String nutzerinput = ""; 
	private int position = 0;
	private static Geldautomat uniqueinstance;
	Iterator Users = Datenbank.createIterator();


	private static final int GESAMTSALDO_ANFRAGE = 1; 
	private static final int AUSZAHLUNG = 2;
	private static final int EINZAHLUNG = 3;
	private static final int ENDE = 4;

	//Konstruktor fuer das Geldautomat Objekt. Hier werden alle Zentralen Objekte des Systems erstellt.
	//dieses Objekt ist ein Singleton, siehe "getInstance()" 
	public Geldautomat() {

		nutzerAuthentifiziert = false;
		aktuelleKontoNummer = 0;  
		bildschirm = new Bildschirm();

		tastenfeld = new Tastenfeld();

		geldausgabeeinheit = new Geldausgabeeinheit(); 
		einzahlungsschlitz = new Einzahlungsschlitz(); 
		datenbank = new Datenbank(); 
	} 


	public void run() {

		startlogin(); 
	} // end while
		// else
		// performTransactions(); // user is now authenticated
		// userAuthenticated = false; // reset before next ATM session
		// currentAccountNumber = 0; // reset before next ATM session
		// screen.displayMessageLine("\nThank you! Goodbye!");
	// end while
	// end method run

	//Methode initialisiert und erstellt ein neues JFrame mit Eingabeaufforderrung und Tastenfeld mit dem man sich im System anmelden kann
	void startlogin() {

		position = 0;
		bildschirm.createlogin(); //Problem mit Layout im Login Fenster Laesst sich mit Layoutmanager Beheben, siehe zeile 60 - 69 in Bildschirm.java
		nutzerinput = "";

		Authentifizieren check = new Authentifizieren();
		bildschirm.Mainframe.revalidate();
		bildschirm.Inputfield2.setText("");
		tastenfeld.setbuttons();
		addtastenfeldlisteners();

		bildschirm.Mainframe.add(tastenfeld.addtastenfeld(), BorderLayout.CENTER); //BorderLayout.CENTER macht hier keinen Sinn, da Mainframe ein flowlayout hat 

		bildschirm.Mainframe.revalidate();
		tastenfeld.BEnter.addActionListener(check);
		bildschirm.Mainframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		bildschirm.Mainframe.setSize(400, 280); 
		bildschirm.Mainframe.setVisible(true);
		//Problem, dass man das Login Fenser groesser und kleiner ziehen kann man hier mit setresizable(false) beheben, dies waehre aber eine brute force loesung
		//eine umstieg auf einen geeigenten Layout Manager oder eine responsive loesung fuer das gesamte Ui waehre eleganter
		
		bildschirm.Mainframe.revalidate();
	}

	//Authetifizierung und evaluation der Eingabedaten 
	public void benutzerAuthentifizieren(int pin) {
		nutzerAuthentifiziert = datenbank.authentifizierenNutzer(pin);

		
		if (nutzerAuthentifiziert) {
			int kontoNummer = datenbank.getaccpin(pin);
			AdminCheck = datenbank.getadmin(pin);
			if (AdminCheck == 0) {											 //AdminCheck sollte als Boolean inplemetiert werden integer ist hier eigentlich unnoetig
				//ist er Login erfolgreich wird der Mainframe JFrame geleert und mit dem Kundenmenue neu angezeigt
				aktuelleKontoNummer = kontoNummer;
				bildschirm.Mainframe.getContentPane().removeAll();
				bildschirm.Mainframe.revalidate();
				erstellemenue();
				bildschirm.Mainframe.add(tastenfeld.addtastenfeld(), BorderLayout.CENTER);
				bildschirm.Mainframe.revalidate();
			}

			else
			//ist die angegebene Pin die eines Adminkontos, wird der FJrame geleert und das Adminmenue erstellt	
			createAdminGUI();
			Iterator UserIterator = Datenbank.createIterator();
			//Variablen benennung unklar, umbenennen um klarer zu machen wozu sie dienen.
			PruefungHinzufuegen check = new PruefungHinzufuegen();
			PruefungLoeschen check2 = new PruefungLoeschen();
			bildschirm.button2.addActionListener(check);
			bildschirm.button3.addActionListener(check2);

			

		} 
		else
			//Fehlermldung bei ungueltigen Logindaten
			bildschirm.messageJLabel3.setText("Ung�ltige Kontonummer oder PIN. Bitte versuchen Sie es erneut."); //War die Authentifizierung nichzt erfolgreich wird der Text angezeigt
	} 

	//string aus dem Eingabetextfeld mit getText() auslesen und an benutzerAuthentifizieren, als int geparset, weitergeben.
	private class Authentifizieren implements ActionListener {     
		public void actionPerformed(ActionEvent e) {

			
			int PIN = Integer.parseInt(bildschirm.Inputfield2.getText());
			
			benutzerAuthentifizieren(PIN);
		}
	}

	//Neues Nutzkonto erstellen, wenn ein Action event vorliegt.
	private class PruefungHinzufuegen implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			
			Datenbank.Adduser();

		}
	}
	//Neues Nutzkonto an einer gegebenen Stelle in der Datenbank loeschen, wenn ein Action event vorliegt.
	private class PruefungLoeschen implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			
			Datenbank.Deleteuser(position);
			position = position - 1;

		}
	}

	//Erstellt das Menues fuer die Kundenansicht, und gibt eine Willkommensnachricht entsprechend dem namen des Nutzerkontos aus
	public void erstellemenue() {
		bildschirm.setSize(300, 150); 
		//die folgende Variablen benennungen sind irrefuehrend
		Kontostandpruefung check1 = new Kontostandpruefung();
		Einzahlungspruefung check2 = new Einzahlungspruefung();
		Abhebungspruefung check3 = new Abhebungspruefung();
		Endepruefung check4 = new Endepruefung();
		bildschirm.Mainframe.getContentPane().removeAll();
		bildschirm.Mainframe.revalidate();
		
		bildschirm.Mainframe.add(tastenfeld.addtastenfeld(), BorderLayout.CENTER);
		bildschirm.erzeugtmenue();
		Konto konto1 = datenbank.getKonto(aktuelleKontoNummer); //Variablenname konto1 ist nicht sprechend und kann zu verwirung fuehren 
		bildschirm.messageJLabel.setText("Willkommen " + konto1.getNutzername()
				+ "                                                                                   ");

		tastenfeld.B1.addActionListener(check1);
		tastenfeld.B2.addActionListener(check3);
		tastenfeld.B3.addActionListener(check2);
		tastenfeld.B4.addActionListener(check4);
		bildschirm.Mainframe.revalidate();
	}


	
	//erstellt Ansicht zum einsehen des Kontostandes
	private class Kontostandpruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			nutzerinput = "";
			durchfuehrenTransaktionen(1);
		}
	}

	//erstellt das Einzahlungsmenue 
	private class Einzahlungspruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			nutzerinput = "";
			durchfuehrenTransaktionen(3);
		}
	}
	
	//erstellt das Auszahlungsmenue, wenn ein actionevent vorleigt (siehe erzeugtAuszahlungsGUI in Bildschirm.java)
	private class Abhebungspruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			nutzerinput = "";
			durchfuehrenTransaktionen(2);
		}
	}

	//Fenster zuruecksetzen und wieder das Login Fenster anzeigen
	private class Endepruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			startlogin();
		}
	}
   
	//Fenster entsprechend der gewaehlten Funktion erstellen 
	private void durchfuehrenTransaktionen(int a) {
		
		Transaktion aktuelleTransaktion = null; 

		aktuelleTransaktion = erstelleTransaktion(a);
		tastenfeld.setbuttons();
		addtastenfeldlisteners();

		nutzerinput = "";
		bildschirm.Inputfield2.setText(nutzerinput);
		
		//Transaktionsfenster wird erstellt, welches ist abhaengig davon, welche Kindklasse von Transaktion die execute Funktion ausfuehrt,
		//also auf welches konkretes Transaktions Objekt "aktuelleTransaktion" verweist
		aktuelleTransaktion.execute();

		Rueckwaertskontrolle Back = new Rueckwaertskontrolle();
		bildschirm.Exit.addActionListener(Back);
		bildschirm.Mainframe.revalidate();

	}
 
	public class Rueckwaertskontrolle implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			

			erstellemenue();
			bildschirm.Mainframe.add(tastenfeld.addtastenfeld(), BorderLayout.CENTER);
			bildschirm.Mainframe.revalidate();
			nutzerinput = "";
			bildschirm.Inputfield2.setText(nutzerinput);
		}
	}

	//leerte den JFrame und erstellt ein neues Transaktions Objekt (Abstrakte Oberklasse), welches ist abhaengig davon, 
	//wecher int uebergeben wurde
	
	private Transaktion erstelleTransaktion(int type) {
		Transaktion temp = null; 
		bildschirm.getContentPane().removeAll();
		bildschirm.revalidate();

		
		//die "Type" uebergabevariable sollte eventuell durch einen string oder Enumerator mit einegeutiger Benennung, anstatt eines ints
		//ersaetzt werden. Das wuerde die Handhabung dieser Mehtode einfacher machen
		if (type == 1) 
			temp = new SaldoAnfrage(aktuelleKontoNummer, bildschirm, datenbank);
		else if (type == 2)
			temp = new Auszahlung(aktuelleKontoNummer, bildschirm, datenbank, tastenfeld, geldausgabeeinheit);
		else if (type == 3) { 
			bildschirm.setSize(400, 250);
			temp = new Einzahlung(aktuelleKontoNummer, bildschirm, datenbank, tastenfeld, einzahlungsschlitz);
		}
		

		return temp; 
	}
	

	//erstllt die Adminoberflaeche
	public void createAdminGUI() {

		bildschirm.Mainframe.getContentPane().removeAll();
		Naechstepruefung Ncheck = new Naechstepruefung();
		Vorgaengerpruefung Pcheck = new Vorgaengerpruefung();
		Endepruefung check4 = new Endepruefung(); //Varaiblenbenennung nicht sprechend, sollte umbenannt werden
		bildschirm.Mainframe.revalidate();
		bildschirm.createAdminseite();
		bildschirm.button1.addActionListener(Ncheck);
		bildschirm.button4.addActionListener(Pcheck);
		bildschirm.Exit.addActionListener(check4);
		bildschirm.Mainframe.revalidate();

	}

	//Actionlistener zu den Buttons des Tastenfelds hinzufuegen
	public void addtastenfeldlisteners() {
		BPruefung BC = new BPruefung();
		BLeeren BC1 = new BLeeren();
		tastenfeld.B1.addActionListener(BC);
		tastenfeld.B2.addActionListener(BC);
		tastenfeld.B3.addActionListener(BC);
		tastenfeld.B4.addActionListener(BC);
		tastenfeld.B5.addActionListener(BC);
		tastenfeld.B6.addActionListener(BC);
		tastenfeld.B7.addActionListener(BC);
		tastenfeld.B8.addActionListener(BC);
		tastenfeld.B9.addActionListener(BC);
		tastenfeld.B0.addActionListener(BC);
		tastenfeld.BClear.addActionListener(BC1);
	}

	//Label des gedrueckten Buttons abfragen und in das Inputfeld schreiben (Bezieht sich auch die Zahltasten)
	public class BPruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			JButton b = (JButton) e.getSource();
			String label = b.getLabel();
			nutzerinput = nutzerinput + label;
			
			bildschirm.Inputfield2.setText(nutzerinput);

		}
	}

	//Inputfeld leeren, wenn der Button gedrueckt wird
	public class BLeeren implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			
			nutzerinput = "";
			bildschirm.Inputfield2.setText(nutzerinput);
		}
	}

	//Actionlistener fuer die Interation zum naechsten Konto in der Adminansicht
	public class Naechstepruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {

			iteriereNutzer(Datenbank.createIterator());
		}
	}

	//Actionlistener fuer das Zurueckgehen zum vorherigen Konto in der Adminansicht
	public class Vorgaengerpruefung implements ActionListener {
		public void actionPerformed(ActionEvent e) {

			letzerIterierterNutzer(Datenbank.createIterator());
		}
	}

	//Daten des in der Datenbank naechsten Nutzerkontos abfragen und anzeigen
	public void iteriereNutzer(Iterator Iterator) {
		if (Iterator.hatNeachstes(position) == true) {
			position = position + 1;
			
			Konto kontoPosition = (Konto) Iterator.next(position);
			bildschirm.messageJLabel2.setText("Nutzername: " + kontoPosition.getNutzername());
			bildschirm.messageJLabel3.setText("Verf�gbares Guthaben: " + kontoPosition.getVerfuegbaresGuthaben());
			bildschirm.messageJLabel4.setText("Verf�gbarer Gesamtsaldo: " + kontoPosition.getGesamtSaldo());
		}

	}

	//Daten des in der Datenbank naechsten Nutzerkontos abfragen und anzeigen
	public void letzerIterierterNutzer(Iterator Iterator) {
		if (Iterator.hatVorheriges(position) == true) {
			position = position - 1;
			Konto kontoPosition = (Konto) Iterator.next(position);
			bildschirm.messageJLabel2.setText("Nutzername: " + kontoPosition.getNutzername());
			bildschirm.messageJLabel3.setText("Verf�gbares Guthaben: " + kontoPosition.getVerfuegbaresGuthaben());
			bildschirm.messageJLabel4.setText("Verf�gbarer Gesamtsaldo: " + kontoPosition.getGesamtSaldo());

		}

	}

	//Singleton Funktion fuer den Geldautomaten, geht sicher, dasss es immer nur eine einzige Instanz von Geldautomat gibt
	//Funktion: erstellt ein neues Geldautomat Objekt, nur dann, wenn "uniqueinstance" gleich null ist
	//und gibt dann diese Variable als rueckgabewert zurueck. 
	public static Geldautomat getinstance() {
		if (uniqueinstance == null) {
			uniqueinstance = new Geldautomat();
		}
		return uniqueinstance;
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