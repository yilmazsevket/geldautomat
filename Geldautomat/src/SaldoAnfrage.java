

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//Kontostand wird abgefragt
public class SaldoAnfrage extends Transaktion
{
   //Eingabe der Kontonummer ist erforderlich 
   public SaldoAnfrage(int nutzerKontoNummer, Bildschirm geldautomatBildschirm, 
      Datenbank geldautomatDatenBank)
   {
      super(nutzerKontoNummer, geldautomatBildschirm, geldautomatDatenBank);
   } 

   //weitere Klassen werden in Betracht gezogen 
   @Override
   public void execute()
   {
     
      Datenbank bankDatenbank = getBankDatenbank();
      Bildschirm bildschirm = getBildschirm();

     
      double Betrag1 = 
         bankDatenbank.getBetrag1(getKontoNummer());

     
      double Betrag2 = 
         bankDatenbank.getBetrag2(getKontoNummer());
      
      
      
       //Kontostand wird berechnet 
      bildschirm.erzeugtGuthabenGUI();
      bildschirm.messageJLabel2.setText("Verfügbares Guthaben: " + Betrag1);
      bildschirm.messageJLabel3.setText("Gesamtsaldo: " + Betrag2);
      bildschirm.Mainframe.revalidate();
      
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
