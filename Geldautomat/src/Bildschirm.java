
/*
*	
*	aktualisiert am: 03.06.2021
*	Aenderungen:
*		- Einfuegen des Kommentarkopfes
*		- Ersaetzen aller Umlaute durch ae, ue und oe
*		- Genaueres Ausvormulieren einzelner Methoden
*		- einige Verbesserungsvorschlaege eingefuegt
*	Version: 2
*  
*	
*/

import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JTextField;

import javax.swing.JLabel;
import javax.swing.JButton;

// Erstelle Klassen-Onjekte / Instanzen von den Importierten Klassen
public class Bildschirm extends JFrame {
	public JFrame Mainframe;
	public static JTextField Inputfield1;
	public static JTextField Inputfield2;
	public static JTextField Inputfield3;
	public static JTextField Inputfield4;
	public JLabel messageJLabel;
	public JLabel messageJLabel2; 
	public JLabel messageJLabel3;
	public JLabel messageJLabel4;
	public JLabel messageJLabel5;
	public JLabel messageJLabel8;
	public JLabel messageJLabel9;
	public JLabel messageJLabel10;
	public JButton loginbutton; 
	public JButton button1;
	public JButton button2;
	public JButton button3;
	public JButton button4;
	public JButton button5;
	public JButton Exit;
	public int accnum = 0;
	public int PIN = 0;
	public JLabel messageJLabel6;
	public JLabel messageJLabel7;

	// Methode zum Anzeigen einer Ausgabe (Nicht in einer neuen Zeile)
	public void anzeigeNachricht(String nachricht) {
		System.out.print(nachricht);
	} 
	// Methode zum Anzeigen einer Ausgabe pro Zeile
	public void anzeigeNachrichtenZeile(String nachricht) {
		System.out.println(nachricht);
	} 

	// $%,.2f bedeutet $-Zeichen mit einer Zahl als float und zwei Dezimalstellen nach dem Komma
	public void anzeigeDollarBetrag(double betrag) {
		System.out.printf("$%,.2f", betrag);
	} 
	
	// Erezuge eine neue Maske / JFrame , die dem Kunden ermöglicht sich in sein Bankkonto einzuloggen
	public void createlogin() {

		Mainframe = new JFrame("Geldautomat");
		messageJLabel4 = new JLabel("Gebe deine Debit/Kreditkartennummer ein danach                            ");
		messageJLabel = new JLabel("  Gebe deine PIN Nummer ein:    ");

		Inputfield1 = new JTextField(10);

		messageJLabel2 = new JLabel(" 														                  ");
		Inputfield2 = new JTextField(10);
		loginbutton = new JButton("Login");
		messageJLabel3 = new JLabel("");
		Mainframe.setLayout(new FlowLayout()); 
		Mainframe.add(messageJLabel4);
		Mainframe.add(messageJLabel); 

		Mainframe.add(Inputfield2);
		Mainframe.add(messageJLabel2);
		// Mainframe.add(loginbutton);
		// add message label
		Mainframe.add(messageJLabel3);
		Inputfield2.setEditable(false);
		Mainframe.repaint();

	}
	// Erzeuge das Menü, welches nach dem Login erscheint

	public void erzeugtmenue() {
		Mainframe.getContentPane().removeAll();
		messageJLabel = new JLabel("Willkommen");
		messageJLabel2 = new JLabel("1 - Kontostand");
		messageJLabel3 = new JLabel("2 - Auszahlung");
		messageJLabel4 = new JLabel("3 - Einzahlung");
		messageJLabel5 = new JLabel("4 - Abbruch");
		Mainframe.setLayout(new FlowLayout()); 
		Mainframe.add(messageJLabel);
		Mainframe.add(messageJLabel2); 
		Mainframe.add(messageJLabel3); 
		Mainframe.add(messageJLabel4);
		Mainframe.add(messageJLabel5);
		Mainframe.repaint();
	}

// GUI für die Anzeige Kontenspezifischer Daten
	public void erzeugtGuthabenGUI() {
		Mainframe.getContentPane().removeAll();
		messageJLabel = new JLabel("Kontostandsinformation:        ");
		messageJLabel2 = new JLabel("Verf�gbares Guthaben:");
		messageJLabel3 = new JLabel("Gesamtsaldo:");
		Exit = new JButton("Zurueck");
		Mainframe.setLayout(new FlowLayout());
		Mainframe.add(messageJLabel);
		Mainframe.add(messageJLabel2);
		Mainframe.add(messageJLabel3);
		Mainframe.add(Exit);
		Mainframe.repaint();
	}

// Menü mit Vorschlägen / Auswahl für glatte Geldbeträge bei Auszahlungsmenü
	public void erzeugtAuszahlungsGUI() {
		Mainframe.getContentPane().removeAll();
		Mainframe.revalidate();
		messageJLabel = new JLabel("Auszahlungs Men�:                       ");
		messageJLabel2 = new JLabel("1 - $20 ");
		messageJLabel3 = new JLabel("2 - $40 ");
		messageJLabel4 = new JLabel("3 - $60 ");
		messageJLabel5 = new JLabel("4 - $100 ");
		messageJLabel6 = new JLabel("5 - $200 ");
		messageJLabel7 = new JLabel("            Waehle einen Betrag zum Auszahlen");
		Exit = new JButton("Abbruch");
		Mainframe.setLayout(new FlowLayout());
		Mainframe.add(messageJLabel);
		Mainframe.add(messageJLabel2);
		Mainframe.add(messageJLabel3);
		Mainframe.add(messageJLabel4);
		Mainframe.add(messageJLabel5);
		Mainframe.add(messageJLabel6);
		Mainframe.add(Exit);
		Mainframe.add(messageJLabel7);
		Mainframe.repaint();

	}

// Maske für die Geldeinzahlung
	public void erzeugtEinzahlungsGUI() {
		Mainframe.getContentPane().removeAll();
		messageJLabel2 = new JLabel("Bitte geben den Einzahlunsbetrag in Cent ein");
		messageJLabel3 = new JLabel("");
		Inputfield2 = new JTextField(10);
		Inputfield2.setEditable(false);
		button1 = new JButton("Einzahlung");
		Exit = new JButton("Abbruch");
		Mainframe.add(messageJLabel2);
		Mainframe.add(messageJLabel3);
		Mainframe.add(Inputfield2);
		Mainframe.add(Exit);
		Mainframe.repaint();
	}

	public void setGUI() {
		repaint();
	}

// Admin-Panel
	public void createAdminseite() {
		messageJLabel = new JLabel("Ansicht Nutzer:");
		messageJLabel2 = new JLabel("Kontonummer:");
		messageJLabel3 = new JLabel("Verfuegbares Guthaben:");
		messageJLabel4 = new JLabel("Gesamtsaldo:");
		messageJLabel5 = new JLabel("________________________________________________");
		button1 = new JButton("Weiter");
		button4 = new JButton("Vorheriger");
		Exit = new JButton("Zur�ck");
		Inputfield1 = new JTextField(10);
		Inputfield2 = new JTextField(10);
		Inputfield3 = new JTextField(10);
		Inputfield4 = new JTextField(10);
		Mainframe.setLayout(new FlowLayout());
		messageJLabel6 = new JLabel("Konto hinzuf�gen: ");
		messageJLabel7 = new JLabel("Nutzer Name: ");
		Mainframe.add(messageJLabel);
		messageJLabel8 = new JLabel("          Kontonummer: ");
		Mainframe.add(messageJLabel2);
		messageJLabel10 = new JLabel("                                       PIN: ");

		messageJLabel9 = new JLabel("              Saldo Nummer: ");
		button2 = new JButton("Hinzuf�gen");
		button3 = new JButton("L�schen");

		Mainframe.add(messageJLabel3);
		Mainframe.add(messageJLabel4);
		Mainframe.add(button4);
		Mainframe.add(button1);
		Mainframe.add(button3);
		Mainframe.add(messageJLabel5);
		Mainframe.add(messageJLabel6);
		Mainframe.add(messageJLabel7);
		Mainframe.add(Inputfield1);
		Mainframe.add(messageJLabel8);
		Mainframe.add(Inputfield2);
		Mainframe.add(messageJLabel10);
		Mainframe.add(Inputfield4);
		Mainframe.add(messageJLabel9);
		Mainframe.add(Inputfield3);

		Mainframe.add(button2);

		Mainframe.add(Exit);
		Mainframe.repaint();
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