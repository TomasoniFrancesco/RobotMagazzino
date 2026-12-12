# RobotMagazzino

Progetto di Linguaggi Formali e Compilatori (UniBG) - Maccari, Tomasoni.
Un linguaggio per programmare un robot di smistamento in un magazzino a griglia.
La mappa del magazzino (`.mappa`) e il programma del robot (`.missione`) sono file separati.

Stato: materiale per il **primo check-in** (grammatiche, esempi, primi controlli).
La GUI arrivera' dopo; per ora il driver e' a riga di comando.

## Struttura

    Code/src/compilerPackage    MapGrammar.g, MissionGrammar.g (ANTLR 3.4), gestione errori, controlli statici
    Code/src/interpreterPackage AST della missione e interprete con i controlli a runtime
    Code/src/modelPackage       modello del magazzino
    Code/src/testerPackage      driver a riga di comando e collaudo automatico degli esempi
    Code/Esempi                 mappe, missioni valide, un file per ogni errore/warning
    Code/lib                    antlr-3.4-complete.jar
    Exe/RobotMagazzino.jar      eseguibile

## Uso (Java 17+)

    cd Code
    ./build.sh            (Windows: build.bat)   rigenera parser e jar
    java -jar ../Exe/RobotMagazzino.jar test Esempi
    java -jar ../Exe/RobotMagazzino.jar run   Esempi/mappe/base.mappa Esempi/missioni/due_consegne.missione
    java -jar ../Exe/RobotMagazzino.jar check Esempi/mappe/base.mappa Esempi/errori_missione/err_PACCO_SCONOSCIUTO.missione
    java -jar ../Exe/RobotMagazzino.jar tokens Esempi/missioni/navetta.missione

## Convenzione dei file di esempio

- `err_CODICE.*`: il primo errore atteso e' `CODICE`; `warn_CODICE.*`: compila con il warning `CODICE`.
- Le missioni dichiarano in testa su quale mappa girano: `// mappa: base.mappa` (anche piu' righe).
- `test` esegue tutto e confronta l'esito con quello atteso dal nome del file.
