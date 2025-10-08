/*
*
*	Bearbeitet am: 05.06.21
*	Version: 1
*	Zusammenfassung: 
*	Iterator ist ein Interface, dass zwei boolean und eine Object Methode zu Implementieren vorgibt.
*	Das Interface wird zum Pruefen, ob das Objekt an einer Belibigen Stelle in einer Arraylist, 
*	die Beliebige Objekttypen enthalten kann, einen Vorgaenger oder Nachfolger hat. 
*	
*/


public interface Iterator {
	
		boolean hatNeachstes(int position);
		Object next(int position);
		boolean hatVorheriges(int position);
	
}
