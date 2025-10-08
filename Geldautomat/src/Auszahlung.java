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


import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Auszahlung extends Transaktion
{
   // Initialisierung der Variablen / Objekten
   private int betrag; 
   private Tastenfeld tastenfeld; 
   private Geldausgabeeinheit geldAusgabeeinheit; 

   // Taste Nummer 6 hat im Auszahlungsmenü die Funktion "ABBRUCH"
   private final static int ABBRECHEN = 6;

   // Konstruktor dieser Klasse "Auszahlung", ruft im inneren den Super-Konstruktor von "Transaktion" auf
   public Auszahlung(int nutzerKontoNummer, Bildschirm geldautomatBildschirm, 
      Datenbank geldautomatDatenBank, Tastenfeld geldautomatTastenfeld, 
      Geldausgabeeinheit geldautomatGeldAusgabeeinheit)
   {
      // Super ist der Kontruktor zu "Transaktion.java"
      super(nutzerKontoNummer, geldautomatBildschirm, geldautomatDatenBank);
     
      // Speichere Instanzobjekte in Variable
      tastenfeld = geldautomatTastenfeld;
      geldAusgabeeinheit = geldautomatGeldAusgabeeinheit;
   } 
   
 
   @Override
   //Fenster wird erstellt, abhaengig davon, welche Kindklasse von Transaktion die execute Funktion ausfuehrt 
   public void execute()
   {
   
      menueAnzeigeBetraege();
   }
     public void transaktion(int betrag){
    	 Datenbank bankDatenbank = getBankDatenbank();
         Bildschirm bildschirm = getBildschirm();
    	 boolean geldAusgegeben = false; 
         double verfuegbaresGuthaben;
         
         
            // Verfügbares Guthaben des jeweiligen Kontos aus der Datenbank in Variable speichern
            verfuegbaresGuthaben = 
               bankDatenbank.getBetrag1(getKontoNummer());
      
            // Überprüfe, ob der gewünschte Auszahlungsbetrag vom Konto gedeckt werden kann
            if (betrag <= verfuegbaresGuthaben)
            {   
              // Überprüfe ob die Geldkasette überhaupt genug Geld beinhaltet, um die Auszahlung durchzuführen
               if (geldAusgabeeinheit.istAusreichendGeldVorhanden(betrag))
               {
                 //Abbuchungsvorgang
                  bankDatenbank.abbuchen(getKontoNummer(), betrag);
                  // Geld ausgeben
                  geldAusgabeeinheit.ausgabeGeld(betrag);  
                  geldAusgegeben = true;  

 // Entsprechender Texte, damit der Kunde weiß, ob ein Fehler vorliegt
                  bildschirm.messageJLabel7.setText("\nDein Geldbetrag" +
                     " wurde augezahlt. Bitte entnehmen Sie das Geld.");
               } 
               else 
            	   bildschirm.messageJLabel7.setText(
                     "\nNicht genuegend Geld im Geldautomaten vorhanden." +
                     "\n\nBitte waehle einen kleineren Betrag.");
            } 
            else 
            {
               bildschirm.messageJLabel7.setText(
                  "\nUnzureichende Deckung Ihres Kontos." +
                  "\n\nBitte waehlen Sie einen kleineren Betrag."); 
            } 
         } 
         
     

 
   private void menueAnzeigeBetraege()
   {
	   
      int nutzerAuswahl = 0;

      // Nehme den gerade angezeigten Bildschirm
      Bildschirm bildschirm = getBildschirm(); 
      // Erzeugt die Auszahlungsansciht von "Bildschirm.java"
      bildschirm.erzeugtAuszahlungsGUI();
      // Setze alle Tastenfelder in den Bildschirm und zentriere die Elemente darin 
      bildschirm.Mainframe.add( tastenfeld.addtastenfeld(), BorderLayout.CENTER);
      // Erzeuge Instanzen der jeweiligen Auszahlungsklassen (weiter unten) 
      auszahlung1 pruefung1 = new auszahlung1();
      auszahlung2 pruefung2 = new auszahlung2();
      auszahlung3 pruefung3 = new auszahlung3();
      auszahlung4 pruefung4 = new auszahlung4();
      auszahlung5 pruefung5 = new auszahlung5();
      // Füge ActionListener an die jeweiligen Tasten (Vorgegebene Auszahlungsbeträge)
      Tastenfeld.B1.addActionListener(pruefung1);
      Tastenfeld.B2.addActionListener(pruefung2);
      Tastenfeld.B3.addActionListener(pruefung3);
      Tastenfeld.B4.addActionListener(pruefung4);
      Tastenfeld.B5.addActionListener(pruefung5);
      
      /**
       *    VERBESSERUNGSVORSCHLAG
       *    Man könnte statt die Auszahlungsbeträge in einer extra Zeile anzuzeigen, diese Beträge in den entsprechenden Tasten anzeigen. So wird das ganze übersichtlicher.
       */
      
      // Aktualisiere das angezeigte Fenster (so was wie die repaint() Methode)
      bildschirm.Mainframe.revalidate();
   }
   
   // Klassen, die eine Auszahlungstransaktion ausführen , je nachdem welche Taste gedrückt wurde, wird die entsprechende Klasse ausgerufen
   public class auszahlung1 implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
        transaktion(20);
      }
   }
   public class auszahlung2 implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
        transaktion(40);
      }
   }
   public class auszahlung3 implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
        transaktion(60);
      }
   }
   public class auszahlung4 implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
        transaktion(100);
      }
   }
   public class auszahlung5 implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
        transaktion(200);
      }
   }
} 




/**************************************************************************
 * (C) Copyright 1992-2014 by Deitel & Associates, Inc. and               *
 * Pearson Education, Inc. All Rights Reserved.                           *
 *                                                                        *
 * DISCLAIMER: The authors and publisher of this book have used their     *
 * best efforts in preparing the book. These efforts include the          *
 * development, research, and testing of the theories and programs        *
 * to determine their effectiveness. The authors and publisher make       *
 * no warranty of any kind, expressed or implied, with regard to these    *
 * programs or to the documentation contained in these books. The authors *
 * and publisher shall not be liable in any event for incidental or       *
 * consequential damages in connection with, or arising out of, the       *
 * furnishing, performance, or use of these programs.                     *
 *************************************************************************/