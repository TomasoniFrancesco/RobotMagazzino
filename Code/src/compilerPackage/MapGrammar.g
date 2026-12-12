/*
 * Grammatica del FILE MAPPA (descrizione del magazzino).
 * E' separata dal programma del robot: la stessa missione puo' essere
 * eseguita su magazzini diversi.
 */
grammar MapGrammar;

options {
  language = Java;
  k = 2;
}

@lexer::header {
package compilerPackage;
}

@lexer::members {
  public SemanticHandler sh;

  public MapGrammarLexer(CharStream input, SemanticHandler sh) {
    this(input);
    this.sh = sh;
  }
}

@header {
package compilerPackage;
import modelPackage.*;
}

@members {
  public SemanticHandler sh;
  public MapBuilder mb;

  public MapGrammarParser(TokenStream input, SemanticHandler sh) {
    this(input);
    this.sh = sh;
    this.mb = new MapBuilder(sh);
  }

  public void displayRecognitionError(String[] tokenNames, RecognitionException e) {
    sh.syntaxError(e, tokenNames);
  }
}

// ---------------------------------------------------------------- parser

mappa returns [Warehouse w]
  : MAGAZZINO (s=STRING)? GRIGLIA wd=INT X ht=INT SC   { mb.grid($s, $wd, $ht); }
    elemento*
    EOF                                                 { $w = mb.finish(); }
  ;

elemento
  : robot
  | ostacolo
  | muro
  | ricarica
  | consegna
  | pacco
  ;

// robot R1 in (0,0) verso est batteria 40 portata 25;
robot
  : k=ROBOT id=ID IN p=posizione VERSO d=direzione BATTERIA b=INT PORTATA c=INT SC
      { mb.robot($k, $id, $p.pos, $p.tk, $d.tk, $b, $c); }
  ;

// ostacolo (3,1) (3,2) (5,5);
ostacolo
  : OSTACOLO (p=posizione { mb.obstacle($p.pos, $p.tk); })+ SC
  ;

// muro (2,0) -> (2,4);   (solo orizzontale o verticale)
muro
  : MURO a=posizione ARROW b=posizione SC   { mb.wall($a.pos, $a.tk, $b.pos, $b.tk); }
  ;

// ricarica (0,7);
ricarica
  : RICARICA (p=posizione { mb.station($p.pos, $p.tk); })+ SC
  ;

// consegna D1 in (9,7);
consegna
  : CONSEGNA id=ID IN p=posizione SC   { mb.delivery($id, $p.pos, $p.tk); }
  ;

// pacco P1 in (5,2) peso 12 destinazione D1;
pacco
  : PACCO id=ID IN p=posizione PESO w=INT DESTINAZIONE d=ID SC
      { mb.parcel($id, $p.pos, $p.tk, $w, $d); }
  ;

posizione returns [Position pos, Token tk]
  : l=LPAREN a=INT COMMA b=INT RPAREN   { $tk = $l; $pos = new Position(MapBuilder.num($a), MapBuilder.num($b)); }
  ;

direzione returns [Token tk]
  : (t=NORD | t=SUD | t=EST | t=OVEST)  { $tk = $t; }
  ;

// ---------------------------------------------------------------- lexer
// le parole chiave stanno prima di ID, quindi hanno la precedenza

MAGAZZINO    : 'magazzino';
GRIGLIA      : 'griglia';
ROBOT        : 'robot';
IN           : 'in';
VERSO        : 'verso';
BATTERIA     : 'batteria';
PORTATA      : 'portata';
OSTACOLO     : 'ostacolo';
MURO         : 'muro';
RICARICA     : 'ricarica';
CONSEGNA     : 'consegna';
PACCO        : 'pacco';
PESO         : 'peso';
DESTINAZIONE : 'destinazione';
NORD         : 'nord';
SUD          : 'sud';
EST          : 'est';
OVEST        : 'ovest';
X            : 'x';

ARROW  : '->';
LPAREN : '(';
RPAREN : ')';
COMMA  : ',';
SC     : ';';

INT    : '0'..'9'+;
ID     : ('a'..'z' | 'A'..'Z' | '_') ('a'..'z' | 'A'..'Z' | '0'..'9' | '_')*;
STRING : '"' (~('"' | '\n' | '\r'))* '"';

COMMENT : '//' ~('\n' | '\r')* { $channel = HIDDEN; };
WS      : (' ' | '\t' | '\r' | '\n')+ { $channel = HIDDEN; };

// qualunque altro carattere: errore lessicale, segnalato e scartato
ERROR  : . { if (sh != null) sh.lexicalError(state.tokenStartLine, state.tokenStartCharPositionInLine, getText()); skip(); };
