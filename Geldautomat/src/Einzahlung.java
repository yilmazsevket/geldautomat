/*
*	
*	aktualisiert am: 07.06.2021
*	Aenderungen:
*		- Einfuegen der Kommentare
*		- Ersaetzen aller Umlaute durch ae, ue und oe
*		- Genauere Beschreibung der Funktionen
*		- einige Verbesserungsvorschlaege eingefuegt
*	Version: 2
*  
*	
*/

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Einzahlung extends Transaktion
{
   private double betrag; 
   private Tastenfeld tastenfeld; 
   private Einzahlungsschlitz einzahlungsSchlitz; 
   private final static int ABBGEBROCHEN = 0; 

   //Initialisieren der Instanzvariablen zur Durchführung einer Einzahlung

   public Einzahlung(int nutzerKontoNummer, Bildschirm geldautomatBildschirm, 
      Datenbank geldautomatDatenBank, Tastenfeld geldautomatTastenfeld, 
      Einzahlungsschlitz geldautomatEinzahlungsSchlitz)
   {
      
      super(nutzerKontoNummer, geldautomatBildschirm, geldautomatDatenBank);

      
      tastenfeld = geldautomatTastenfeld;
      einzahlungsSchlitz = geldautomatEinzahlungsSchlitz;
   } 

   //Methode zum Aufruf/Anzeigen der Eingabeaufforderungsmaske
   @Override
   public void execute()
   {
	   eingabeaufforderungEinzahlungsbetrag();
   }

   //Methode um eine Einzahlung durchzuführen
   public void macheeinzahlung(double betrag){
      Datenbank bankDatabase = getBankDatenbank(); 
      Bildschirm screen = getBildschirm(); 
      
      //Überprüfung ob ein Betrag eingegeben wurde, wenn ja wird die Variable umschlagErhalten auf true gesetzt
      if (betrag != ABBGEBROCHEN)
      {
         
         screen.messageJLabel2.setText( "\nBitte legen Sie einen Einzahlungsumschlag ein " + betrag);

         
         boolean umschlagErhalten = einzahlungsSchlitz.istEinzahlungsumschlagEingegangen();

      //Einzahlung wird auf das entsprechende Konto durchgeführt (Gesamtsaldo)     
         if (umschlagErhalten)
         {  
        	 screen.messageJLabel2.setText("\nDein Umschlag wurde " + 
               "eingereicht.\nNOTE: Das gerade eingezahlte Geld wird nicht ");
              screen.messageJLabel3.setText("verf�gbar sein, bis wir die H�he des" +
               "des beiliegenden Bargelds �berpr�ft haben und Ihre Schecks eingel�st sind.");
            
            
            bankDatabase.gutschrift(getKontoNummer(), betrag); 
         } 
         else 
         {
        	 screen.messageJLabel2.setText("\nDu hast keinen " +
               "Umschlag eingelegt, der Geldautomat bricht die Transaktion ab.");
         } 
      } 
      else  
      {
    	  screen.messageJLabel2.setText("\nAbgebrochene Transaktion...");
      } 
   } 

   //Methode, die eine Eingabemaske inkl. Tastenfeld erzeugt 
   private void eingabeaufforderungEinzahlungsbetrag()
   {
      Bildschirm bildschirm = getBildschirm(); 

      
      bildschirm.erzeugtEinzahlungsGUI();
      bildschirm.Mainframe.add( tastenfeld.addtastenfeld(), BorderLayout.CENTER);
      Depositcheck check1 = new Depositcheck();  
      tastenfeld.BEnter.addActionListener( check1 );
      bildschirm.Mainframe.revalidate();
      
      
          
      } 
  //Klasse die den Listener für den Depositcheck implementiert
   private class Depositcheck implements ActionListener
   {
      public void actionPerformed( ActionEvent e )
      {
   	   
         double input = Integer.parseInt( bildschirm.Inputfield2.getText() );
         double betrag = input / 100;
        
         macheeinzahlung(betrag);
       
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