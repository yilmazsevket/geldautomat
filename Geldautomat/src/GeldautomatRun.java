/*
*	Bearbeitet am: 05.06.21
*	Version: 1
*	Zusammenfassung: 
*	In dieser Klasse befindet sich die main Methode des Progamms.
*	Es wird das Geldautomat-Singleton Objekt erstellt und das Login Fenster mit .run() erstellt.
*	
*/

public class GeldautomatRun
{
   //Main Klasse des gesamten Programms 
   public static void main(String[] args)
   {
	  //Geldautomat Objekt erzeugen. Dies geschieht ueber die Singleton Funktion, getInstance(), der Geldautomat Klasse.
      Geldautomat derGeldautomat = Geldautomat.getinstance();
      
      //Fenster und alle dazugehoerigen Components und Container mittels Untermethoden erstellen.
      derGeldautomat.run();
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
