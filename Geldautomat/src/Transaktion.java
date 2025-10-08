

//Transaktion wird unter Berücksichtigug einiger Klassen gebildet 
public abstract class Transaktion
{
   private int kontoNummer; 
   protected Bildschirm bildschirm; 
   private Datenbank bankDatenbank; 

   //public bedeutet, dass auch von anderen Klassen auf die Klasse , in der die Methode steht, zugegriffen werden kann. Sie ist also für andere Klassen  sichtbar
   public Transaktion(int nutzerKontoNummer, Bildschirm geldautomatBildschirm, 
      Datenbank gaBankDatenbank)
   {
      kontoNummer = nutzerKontoNummer;
      bildschirm = geldautomatBildschirm;
      bankDatenbank = gaBankDatenbank;
   } 

    //Eingabe der Kontonummer ist erforderlich
   public int getKontoNummer()
   {
      return kontoNummer; 
   } 

   
   public Bildschirm getBildschirm()
   {
      return bildschirm;
   } 

   
   public Datenbank getBankDatenbank()
   {
      return bankDatenbank;
   } 

   //Transaktion wird durchgeführt
   abstract public void execute();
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
