/*
*	aktualisiert am: 03.06.21
*	Aenderungen:
*		- Einfuegen des Kommentarkopfes
*		- Ersaetzen aller Umlaute durch ae, ue und oe
*	Version: 2
*	Synopse: 
*	Diese Klasse dient keinem Realen zweck und sollte gestrichen werdn. Grund: Siehe Bemerkung
*	
*/


public class KontoFabrik extends Konto {
	
	/*[Bemerkung: Diese Klasse ist nutzlos und sollte eintfernt werden. Sie diehnt keinem Zweck.  
	Es wird ein neues Konto Objekt via super Konstruktor
	erstellt und dann mit den selben Daten, die schon mit Konstruktor eingetragen wurden 
	durch die setter Methoden aus Konto in der selben weise, wie es schon der Konto Konstruktor tut
	erneut ueberschrieben. Es entsteht kein mehrwert darurch.
	Zudem wird das Feld "KontoFabrik" im gesamten Projekt nicht einmal aufgerufen.
	Daher meine Empfehlung: Klasse streichen].
	*/
	
	public KontoFabrik(String nutzername, int dieKontoNummer, int diePIN, double dasVerfuegbareGuthaben,
			double derGesamtSaldo, int istAdmin) {
		super(nutzername, dieKontoNummer, diePIN, dasVerfuegbareGuthaben, derGesamtSaldo, istAdmin);
		setNutzername(nutzername);
		setKontoNummer(dieKontoNummer);
		setPin(diePIN);
		setVerfuegbaresGuthaben(dasVerfuegbareGuthaben);
		setGesamtSaldo(derGesamtSaldo);
		setAdmin(istAdmin);
	}  
}
