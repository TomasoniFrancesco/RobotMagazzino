/*
 * Grammatica del PROGRAMMA MISSIONE del robot.
 * I riferimenti a pacchi e consegne vengono controllati sulla mappa gia' caricata.
 */
grammar MissionGrammar;

options {
  language = Java;
  k = 2;
}

@lexer::header {
package compilerPackage;
}

@lexer::members {
  public SemanticHandler sh;

  public MissionGrammarLexer(CharStream input, SemanticHandler sh) {
    this(input);
    this.sh = sh;
  }
}

@header {
package compilerPackage;
import java.util.ArrayList;
import java.util.List;
import interpreterPackage.Ast;
import interpreterPackage.Ast.*;
import modelPackage.Warehouse;
}

@members {
  public SemanticHandler sh;
  public MissionChecker mc;

  public MissionGrammarParser(TokenStream input, SemanticHandler sh, Warehouse w) {
    this(input);
    this.sh = sh;
    this.mc = new MissionChecker(sh, w);
  }

  public void displayRecognitionError(String[] tokenNames, RecognitionException e) {
    sh.syntaxError(e, tokenNames);
  }
}

// ================================================================ struttura

missione returns [Ast.Mission m]
  : MISSIONE id=ID LBRACE b=blocco RBRACE EOF
      { $m = new Ast.Mission($id.text, $b.list); }
  ;

blocco returns [List<Instr> list]
@init { $list = new ArrayList<Instr>(); boolean stopped = false, warned = false; }
  : ( i=istruzione
      {
        if (stopped && !warned) { mc.unreachable($i.start); warned = true; }
        if ($i.ins != null) $list.add($i.ins);
        if ($i.ins instanceof Ferma) stopped = true;
      }
    )*
  ;

// ================================================================ istruzioni

istruzione returns [Instr ins]
  : k=AVANZA (n=INT)? SC                    { $ins = mc.avanza($k, $n); }
  | k=RUOTA (s=DESTRA | s=SINISTRA) SC      { $ins = mc.ruota($k, $s); }
  | k=RACCOGLI (id=ID)? SC                  { $ins = mc.raccogli($k, $id); }
  | k=DEPOSITA (id=ID)? SC                  { $ins = mc.deposita($k, $id); }
  | k=RICARICA SC                           { $ins = mc.ricarica($k); }
  | k=FERMA SC                              { $ins = mc.ferma($k); }
  | k=RIPETI n=INT LBRACE b=blocco RBRACE SC?
                                            { $ins = mc.ripeti($k, $n, $b.list); }
  | k=MENTRE c=condizione LBRACE b=blocco RBRACE SC?
                                            { $ins = mc.mentre($k, $c.c, $b.list); }
  | s2=istruzioneSe SC?                     { $ins = $s2.ins; }
  ;

// se ... { } altrimenti se ... { } altrimenti { }
istruzioneSe returns [Instr ins]
@init { List<Instr> other = null; }
  : k=SE c=condizione LBRACE t=blocco RBRACE
    ( ALTRIMENTI
      ( LBRACE e=blocco RBRACE              { other = $e.list; }
      | s=istruzioneSe                      { other = new ArrayList<Instr>(); other.add($s.ins); }
      )
    )?
    { $ins = mc.se($k, $c.c, $t.list, other); }
  ;

// ================================================================ condizioni
// precedenza: non > e > o

condizione returns [Cond c]
  : a=condE { $c = $a.c; } ( O b=condE { $c = new Or($c, $b.c); } )*
  ;

condE returns [Cond c]
  : a=condNon { $c = $a.c; } ( E b=condNon { $c = new And($c, $b.c); } )*
  ;

condNon returns [Cond c]
  : NON a=condNon       { $c = new Not($a.c); }
  | b=condAtomo         { $c = $b.c; }
  ;

condAtomo returns [Cond c]
  : OSTACOLO                                { $c = mc.sensor(Sensor.OSTACOLO, null); }
  | LIBERO                                  { $c = mc.sensor(Sensor.LIBERO, null); }
  | SU PACCO (id=ID)?                       { $c = mc.sensor(Sensor.SU_PACCO, mc.parcel($id)); }
  | SU CONSEGNA (id=ID)?                    { $c = mc.sensor(Sensor.SU_CONSEGNA, mc.delivery($id)); }
  | SU RICARICA                             { $c = mc.sensor(Sensor.SU_RICARICA, null); }
  | TRASPORTA (id=ID)?                      { $c = mc.sensor(Sensor.TRASPORTA, mc.parcel($id)); }
  | RIVOLTO d=direzione                     { $c = mc.sensor(Sensor.RIVOLTO, $d.text); }
  | l=espr op=confronto r=espr              { $c = mc.compare($l.e, $op.tk, $r.e); }
  | LPAREN x=condizione RPAREN              { $c = $x.c; }
  ;

confronto returns [Token tk]
  : (t=LT | t=LE | t=GT | t=GE | t=EQ | t=NE) { $tk = $t; }
  ;

direzione
  : NORD | SUD | EST | OVEST
  ;

// ================================================================ espressioni intere

espr returns [Expr e]
  : a=termine { $e = $a.e; }
    ( PLUS b=termine  { $e = new BinOp($e, true, $b.e); }
    | MINUS b=termine { $e = new BinOp($e, false, $b.e); }
    )*
  ;

termine returns [Expr e]
  : n=INT                 { $e = mc.number($n); }
  | BATTERIA              { $e = new Read(Quantity.BATTERIA, null); }
  | CARICO                { $e = new Read(Quantity.CARICO, null); }
  | PORTATA               { $e = new Read(Quantity.PORTATA, null); }
  | RIMASTI               { $e = new Read(Quantity.RIMASTI, null); }
  | PESO (id=ID)?         { $e = new Read(Quantity.PESO, mc.parcel($id)); }
  ;

// ================================================================ lexer

MISSIONE   : 'missione';
AVANZA     : 'avanza';
RUOTA      : 'ruota';
DESTRA     : 'destra';
SINISTRA   : 'sinistra';
RACCOGLI   : 'raccogli';
DEPOSITA   : 'deposita';
RICARICA   : 'ricarica';
FERMA      : 'ferma';
RIPETI     : 'ripeti';
MENTRE     : 'mentre';
SE         : 'se';
ALTRIMENTI : 'altrimenti';

OSTACOLO   : 'ostacolo';
LIBERO     : 'libero';
SU         : 'su';
PACCO      : 'pacco';
CONSEGNA   : 'consegna';
TRASPORTA  : 'trasporta';
RIVOLTO    : 'rivolto';
NORD       : 'nord';
SUD        : 'sud';
EST        : 'est';
OVEST      : 'ovest';

BATTERIA   : 'batteria';
CARICO     : 'carico';
PORTATA    : 'portata';
PESO       : 'peso';
RIMASTI    : 'rimasti';

NON        : 'non';
E          : 'e';
O          : 'o';

LE     : '<=';
GE     : '>=';
LT     : '<';
GT     : '>';
EQ     : '==';
NE     : '!=';
PLUS   : '+';
MINUS  : '-';
LBRACE : '{';
RBRACE : '}';
LPAREN : '(';
RPAREN : ')';
SC     : ';';

INT    : '0'..'9'+;
ID     : ('a'..'z' | 'A'..'Z' | '_') ('a'..'z' | 'A'..'Z' | '0'..'9' | '_')*;

COMMENT : '//' ~('\n' | '\r')* { $channel = HIDDEN; };
WS      : (' ' | '\t' | '\r' | '\n')+ { $channel = HIDDEN; };

ERROR  : . { if (sh != null) sh.lexicalError(state.tokenStartLine, state.tokenStartCharPositionInLine, getText()); skip(); };
