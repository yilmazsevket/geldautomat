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

import java.util.ArrayList;

public class Datenbank
{
   //Anlegen eines Arrays zur Speicherung der Konten
   static ArrayList<Konto> konto = new ArrayList<Konto>() ; 
   
   //Anlegen von verschiedenen Konten und Hinzufügen zu der ArrayList konto
   public Datenbank()
   {
      
      Konto konto1 = new Konto("Kunde1", 12345, 11111, 1000.0, 1200.0, 0);
      Konto konto2 = new Konto("Kunde2", 98765, 22222, 200.0, 200.0, 0);
      Konto konto3 = new Konto("Kunde3", 19234, 33333, 200.0, 200.0, 0);
      Konto konto4 = new Konto("Manager1", 99999, 00000, 0, 0, 1);
      konto.add(konto1);
      konto.add(konto2);
      konto.add(konto3);
      konto.add(konto4);
   } 
   
   //Methode die anhand der Kontonummer das dazugehörige Konto zurückgibt

   public Konto getKonto(int accountnumber)
   {
      
      for (Konto aktuellesKonto : konto)
      {
         
         if (aktuellesKonto.getKontoNummer() == accountnumber)
            return aktuellesKonto;
      } 

      return null; 
   }

   //Methode die anhand des Pins das aktuelle Konto zurückgibt
   //Sicherheitsrisiko, da der Login sowohl mit der Kontonummer als auch mit der Pin erfolgen sollte
   private Konto getKontoPin(int PIN)
   {
      
      for (Konto aktuellesKonto : konto)
      {
        
         if (aktuellesKonto.GetPin() == PIN)
            return aktuellesKonto;
      } 

      return null; 
   } 

   //Methode die den Benutzer anhand der Pin authentifiziert
   public boolean authentifizierenNutzer(int userPIN)
   {
     
      Konto nutzerKonto = getKontoPin(userPIN);

    
     
      if (nutzerKonto != null)
         return nutzerKonto.ueberpruefungPIN(userPIN);
      else
         return false; 
   } 

   //Methode die das verfügbare Guthaben des übergebenen Kontos zurückgibt
   // VERBESSERUNGSVORSCHLAG: Name sollte geändert werden, weil Betrag1 und Betrag2 nicht aussagekräftig sind.
   public double getBetrag1(int nutzerKontoNummer)
   {
      return getKonto(nutzerKontoNummer).getVerfuegbaresGuthaben();
   }

   //Methode die den Gesamtsaldo des übergebenen Kontos zurückgibt 
   // VERBESSERUNGSVORSCHLAG:  Name sollte geändert werden, weil Betrag1 und Betrag2 nicht aussagekräftig sind.
   public double getBetrag2(int nutzerKontoNummer)
   {
      return getKonto(nutzerKontoNummer).getGesamtSaldo();
   } 

   //Methode die einen übergebenen Betrag auf das übergebene Konto bucht
   public void gutschrift(int nutzerKontoNummer, double betrag)
   {
      getKonto(nutzerKontoNummer).gutschrift(betrag);
   } 

   //Methode die einen übergebenen Betrag von dem übergebenen Konto abbucht
   public void abbuchen(int nutzerKontoNummer, double betrag)
   {
      getKonto(nutzerKontoNummer).abbuchung(betrag);
   } 
   
   //Methode die zu einem übergebenen Konto zurückgibt ob das Konto ein Administrator ist oder nicht
   //BEMERKUNG: Änderung des Rückgabewerts in BOOLEAN, da nur auf true oder false geprüft wird.
   public int getadmin(int nutzerKontoNummer)
   {
	   return getKontoPin(nutzerKontoNummer).getIstAdmin();  
   }


   //Anlegen eines Objekts vom Typ KontoIterator und Übergeben einer Arraylist vom Typ Konto mit dem Namen "konto"
   public static Iterator createIterator() {
		return new KontoIterator(konto);
	}
   
   //Methode die die Kontonummer zu einer zugehörigen PIN zurückgibt
  public int getaccpin(int PIN){
	   for (Konto aktuellesKonto : konto)
	      {
	         
	         if (aktuellesKonto.GetPin() == PIN)
	            return aktuellesKonto.getKontoNummer();
	         else
	        	 return 1;
	      } 
	return PIN;
   }
   
   //Methode, die einen Benutzer mit Name, Kontonummer, Pin und Saldo zur Arraylist "konto" hinzufügt
  public static void Adduser(){

   //Auslesen der Eingabefelder und Speicherung der Inhalte in den entsprechenden Variablen
	  String name = Bildschirm.Inputfield1.getText();
	  int kontonummer = Integer.parseInt( Bildschirm.Inputfield2.getText() );
	  int pin = Integer.parseInt( Bildschirm.Inputfield4.getText() );
	  int saldo = Integer.parseInt( Bildschirm.Inputfield3.getText() );
	  
      //Anlegen eines Kontos mit dem Parametern, die aus den Eingabefeldern gelesen wurden
	  Konto neueskonto = new Konto(name, kontonummer, pin, saldo, saldo, 0);
	  konto.add(neueskonto);
	 
    //Leeren der Eingabefelder
	 Bildschirm.Inputfield1.setText("");
	 Bildschirm.Inputfield2.setText("");
	 Bildschirm.Inputfield3.setText("");
	 Bildschirm.Inputfield4.setText("");
  }

  //Methode um einen Benutzer anhand der Position im Array zu löschen
public static void Deleteuser(int position) {
	konto.remove(position);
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