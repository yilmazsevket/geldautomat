/*
*	Bearbeitet am: 06.06.21
*	Version: 1
*	Zusammenfassung: 
*	KontoIterator Implementiert die Methoden des Iterator Interfaces
*	Die Methoden werden zum Ueberpruefen, ob ein Objekt an einer Stelle Vorgaenger oder Nachfolger hat
*	
*	Bemerkung: Der Sinn dieser Klasse haelt sich in Grenzen, da man, hier fuer jede Abfrage, eine neue Arrayliste erstellt und dann die Methoden
*	darauf anwendet, wenn man auch einfach alle Methoden in der Datenbank Klasse implementieren koente, wo man direkten Zugriff auf die immer Aktuelle
*	Konten Arraylist hat. 
*	Der Name dieser Klasse ist ebendfalls nicht ganz zutrefffend, da hier eigentlich nicht Iteriert wird, sondern nur geprueft,
* 	ob es Vorgaenger oder Nachfolger gibt, und ein Objekt an einer uebergebenen Stelle geliefert wird. 
* 	Klasse sollte ueberarbeitet werden, siehe Bemerkungen weiter unten.
*	
*/

import java.util.ArrayList;



public class KontoIterator implements Iterator {
    ArrayList<Konto> konten;
    
    /* Konstruktor des KontoIterator Objekts, es wir die als Parameter uebergebene Arraylist der Variable konten zu gewiesen
     * Die Arraylist muss dabei Objekte von Typ Konto enthalten
     *Bemerkung: Uebergabevariable "konten2" ist nicht sprechend, sollte durch etwas wie PKonten (fuer ParameterKonten) ersaetzt werden.
     */
    public KontoIterator(ArrayList<Konto> konten2) { 
		this.konten = konten2;
	} 
    
    
    /*@Override fehlt hier, die Funktionalitaet wird daduch nicht eingeschraenkt, es sollte aber dennoch eingefuegt werden,
    *da so Sichtbar gemacht wird das es sich um eine Interface Methode handelt.
    *Mehtode ueberprueft, ob das Objekt an der uebergebenen Stelle einen Nachfolger hat. Gibt true zurueck wenn dem so ist, andernfalls false.
    *Bemerkung: diese Implementierung fuehrt zu einer out of bounds Exception, wenn man in der Adminansicht versucht weiter zu iterieren, wenn man 
    *sich bereits am Ende der Arraylist befindet. Dies wuerde sich durch den Ausdruck position "position>= konten.size()-1" in der if Bedingung beheben.
    */
	public boolean hatNeachstes(int position) {  
		if (position >= konten.size()) {
			return false;
		} else {
			return true;
		}
	}
	
	/*Bemerkung: Achtung! Der Name dieser Methode ist Irrefuehrend! Sie gibt >nicht< das naechste Objekt in der Arraylist zurueck, 
	*der Name im Interface oder die Implementierung sollte geaendert werden. Z.B. zu konten.get(position+1); 
	*Dabei muss man noch beachten, dass man ueberpruefen muss, ob es ueberhaupt ein naechstes Konto gibt. Mann sollte also hatNeachstes aufrufen.
	*Lieferte hatNeachstes dann false gibt man null zurueck, wenn nicht gibt man das naechste Objekt zurueck.
	*Die Mehtode gibt das Konto Objekt an der uebergebenen Stelle zurueck. 
	 */
	@Override 
	public Object next(int position) {
		Konto kontoEintrag = konten.get(position);
		return kontoEintrag;
	}


	
	/*ueberprueft, ob man die Position 0 uebergebenhat und man sich somit am Anfang der Arraylist befindet, liefert false, wenn dem so ist, ansonsten true.
	 *Bemerkung: Mit dieser Implementierung kann man aber nicht sicher gehen, dass ein Element auch sicher ein Vorheriges hat.
	 *Es kann unter Umstaenden sein, dass eine Position in einer Arrayliste gleich null ist. Dieser Fall wird hier nicht beachtet
	 *und wuerde einen Fehler hervor rufen.
	 */
	@Override	 
	public boolean hatVorheriges(int position) {
		if(position == 0)
		return false;
		else
			return true;
	}
	



	

}
