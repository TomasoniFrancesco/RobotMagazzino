package compilerPackage;

/**
 * Catalogo di tutti gli errori e warning del compilatore.
 * Numerazione:  0-9 lessicali/sintattici, 10-29 mappa, 30-49 missione (statici),
 *               50-69 runtime (interprete), 100+ warning.
 */
public enum ErrorCode {
	// ---- lessicali e sintattici ----
	LEXICAL_ERROR(0, "Simbolo non riconosciuto"),
	SYNTAX_ERROR(1, "Errore di sintassi"),

	// ---- semantici del file mappa ----
	DIMENSIONI_NON_VALIDE(10, "Dimensioni della griglia non valide (ammesse da 2 a 40 per lato)"),
	FUORI_MAPPA(11, "Posizione fuori dalla griglia"),
	CELLA_OCCUPATA(12, "La cella e' gia' occupata da un altro elemento"),
	ID_DUPLICATO(13, "Identificatore gia' definito"),
	DESTINAZIONE_INESISTENTE(14, "Il pacco ha una destinazione che non esiste"),
	ROBOT_ASSENTE(15, "La mappa non definisce nessun robot"),
	ROBOT_DUPLICATO(16, "E' ammesso un solo robot"),
	VALORE_NON_VALIDO(17, "Valore numerico non valido (deve essere maggiore di zero)"),
	MURO_NON_RETTILINEO(18, "Un muro deve essere orizzontale o verticale"),

	// ---- semantici del programma missione ----
	PACCO_SCONOSCIUTO(30, "Il pacco non esiste nella mappa"),
	CONSEGNA_SCONOSCIUTA(31, "Il punto di consegna non esiste nella mappa"),
	PARAMETRO_NON_VALIDO(32, "Il valore deve essere maggiore di zero"),
	SPOSTAMENTO_IMPOSSIBILE(33, "Lo spostamento e' piu' lungo del magazzino: il robot uscirebbe di sicuro dalla mappa"),

	// ---- runtime (interprete) ----
	COLLISIONE(50, "Il robot urterebbe un ostacolo"),
	USCITA_MAPPA(51, "Il robot uscirebbe dalla mappa"),
	BATTERIA_ESAURITA(52, "Energia insufficiente"),
	PORTATA_SUPERATA(53, "Il carico supererebbe la portata massima del robot"),
	PACCO_ASSENTE(54, "Nessun pacco da raccogliere in questa cella"),
	PACCO_NON_A_BORDO(55, "Il robot non sta trasportando il pacco da depositare"),
	RICARICA_NON_DISPONIBILE(56, "Il robot non si trova su una stazione di ricarica"),
	PACCO_GIA_CONSEGNATO(57, "Il pacco e' gia' stato consegnato"),
	LIMITE_PASSI(58, "Superato il numero massimo di passi: probabile ciclo infinito"),

	// ---- warning ----
	PACCO_TROPPO_PESANTE(100, "Il pacco pesa piu' della portata del robot: non potra' mai essere trasportato"),
	NESSUNA_RICARICA(101, "Nella mappa non c'e' nessuna stazione di ricarica"),
	CONSEGNA_INUTILIZZATA(102, "Nessun pacco e' destinato a questo punto di consegna"),
	BLOCCO_MAI_ESEGUITO(103, "Il blocco non verra' mai eseguito"),
	CONDIZIONE_COSTANTE(104, "La condizione non dipende dallo stato del robot: e' sempre uguale"),
	CODICE_IRRAGGIUNGIBILE(105, "Istruzione irraggiungibile dopo 'ferma'"),
	CONSEGNE_INCOMPLETE(106, "Missione terminata ma alcuni pacchi non sono stati consegnati");

	public final int number;
	public final String message;

	ErrorCode(int number, String message) {
		this.number = number;
		this.message = message;
	}

	public boolean isWarning() { return number >= 100; }
	public boolean isRuntime() { return number >= 50 && number < 100; }
	public boolean isSyntactic() { return number < 10; }

	public String category() {
		if (number == 0) return "Errore lessicale";
		if (number == 1) return "Errore sintattico";
		if (isWarning()) return "Warning";
		if (isRuntime()) return "Errore a runtime";
		return "Errore semantico";
	}
}
