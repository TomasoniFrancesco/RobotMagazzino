// $ANTLR 3.4 src/compilerPackage/MissionGrammar.g 2026-12-10 10:03:01

package compilerPackage;
import java.util.ArrayList;
import java.util.List;
import interpreterPackage.Ast;
import interpreterPackage.Ast.*;
import modelPackage.Warehouse;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked"})
public class MissionGrammarParser extends Parser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "ALTRIMENTI", "AVANZA", "BATTERIA", "CARICO", "COMMENT", "CONSEGNA", "DEPOSITA", "DESTRA", "E", "EQ", "ERROR", "EST", "FERMA", "GE", "GT", "ID", "INT", "LBRACE", "LE", "LIBERO", "LPAREN", "LT", "MENTRE", "MINUS", "MISSIONE", "NE", "NON", "NORD", "O", "OSTACOLO", "OVEST", "PACCO", "PESO", "PLUS", "PORTATA", "RACCOGLI", "RBRACE", "RICARICA", "RIMASTI", "RIPETI", "RIVOLTO", "RPAREN", "RUOTA", "SC", "SE", "SINISTRA", "SU", "SUD", "TRASPORTA", "WS"
    };

    public static final int EOF=-1;
    public static final int ALTRIMENTI=4;
    public static final int AVANZA=5;
    public static final int BATTERIA=6;
    public static final int CARICO=7;
    public static final int COMMENT=8;
    public static final int CONSEGNA=9;
    public static final int DEPOSITA=10;
    public static final int DESTRA=11;
    public static final int E=12;
    public static final int EQ=13;
    public static final int ERROR=14;
    public static final int EST=15;
    public static final int FERMA=16;
    public static final int GE=17;
    public static final int GT=18;
    public static final int ID=19;
    public static final int INT=20;
    public static final int LBRACE=21;
    public static final int LE=22;
    public static final int LIBERO=23;
    public static final int LPAREN=24;
    public static final int LT=25;
    public static final int MENTRE=26;
    public static final int MINUS=27;
    public static final int MISSIONE=28;
    public static final int NE=29;
    public static final int NON=30;
    public static final int NORD=31;
    public static final int O=32;
    public static final int OSTACOLO=33;
    public static final int OVEST=34;
    public static final int PACCO=35;
    public static final int PESO=36;
    public static final int PLUS=37;
    public static final int PORTATA=38;
    public static final int RACCOGLI=39;
    public static final int RBRACE=40;
    public static final int RICARICA=41;
    public static final int RIMASTI=42;
    public static final int RIPETI=43;
    public static final int RIVOLTO=44;
    public static final int RPAREN=45;
    public static final int RUOTA=46;
    public static final int SC=47;
    public static final int SE=48;
    public static final int SINISTRA=49;
    public static final int SU=50;
    public static final int SUD=51;
    public static final int TRASPORTA=52;
    public static final int WS=53;

    // delegates
    public Parser[] getDelegates() {
        return new Parser[] {};
    }

    // delegators


    public MissionGrammarParser(TokenStream input) {
        this(input, new RecognizerSharedState());
    }
    public MissionGrammarParser(TokenStream input, RecognizerSharedState state) {
        super(input, state);
    }

    public String[] getTokenNames() { return MissionGrammarParser.tokenNames; }
    public String getGrammarFileName() { return "src/compilerPackage/MissionGrammar.g"; }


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



    // $ANTLR start "missione"
    // src/compilerPackage/MissionGrammar.g:51:1: missione returns [Ast.Mission m] : MISSIONE id= ID LBRACE b= blocco RBRACE EOF ;
    public final Ast.Mission missione() throws RecognitionException {
        Ast.Mission m = null;


        Token id=null;
        List<Instr> b =null;


        try {
            // src/compilerPackage/MissionGrammar.g:52:3: ( MISSIONE id= ID LBRACE b= blocco RBRACE EOF )
            // src/compilerPackage/MissionGrammar.g:52:5: MISSIONE id= ID LBRACE b= blocco RBRACE EOF
            {
            match(input,MISSIONE,FOLLOW_MISSIONE_in_missione73); 

            id=(Token)match(input,ID,FOLLOW_ID_in_missione77); 

            match(input,LBRACE,FOLLOW_LBRACE_in_missione79); 

            pushFollow(FOLLOW_blocco_in_missione83);
            b=blocco();

            state._fsp--;


            match(input,RBRACE,FOLLOW_RBRACE_in_missione85); 

            match(input,EOF,FOLLOW_EOF_in_missione87); 

             m = new Ast.Mission((id!=null?id.getText():null), b); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return m;
    }
    // $ANTLR end "missione"



    // $ANTLR start "blocco"
    // src/compilerPackage/MissionGrammar.g:56:1: blocco returns [List<Instr> list] : (i= istruzione )* ;
    public final List<Instr> blocco() throws RecognitionException {
        List<Instr> list = null;


        MissionGrammarParser.istruzione_return i =null;


         list = new ArrayList<Instr>(); boolean stopped = false, warned = false; 
        try {
            // src/compilerPackage/MissionGrammar.g:58:3: ( (i= istruzione )* )
            // src/compilerPackage/MissionGrammar.g:58:5: (i= istruzione )*
            {
            // src/compilerPackage/MissionGrammar.g:58:5: (i= istruzione )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==AVANZA||LA1_0==DEPOSITA||LA1_0==FERMA||LA1_0==MENTRE||LA1_0==RACCOGLI||LA1_0==RICARICA||LA1_0==RIPETI||LA1_0==RUOTA||LA1_0==SE) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:58:7: i= istruzione
            	    {
            	    pushFollow(FOLLOW_istruzione_in_blocco121);
            	    i=istruzione();

            	    state._fsp--;



            	            if (stopped && !warned) { mc.unreachable((i!=null?((Token)i.start):null)); warned = true; }
            	            if ((i!=null?i.ins:null) != null) list.add((i!=null?i.ins:null));
            	            if ((i!=null?i.ins:null) instanceof Ferma) stopped = true;
            	          

            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return list;
    }
    // $ANTLR end "blocco"


    public static class istruzione_return extends ParserRuleReturnScope {
        public Instr ins;
    };


    // $ANTLR start "istruzione"
    // src/compilerPackage/MissionGrammar.g:69:1: istruzione returns [Instr ins] : (k= AVANZA (n= INT )? SC |k= RUOTA (s= DESTRA |s= SINISTRA ) SC |k= RACCOGLI (id= ID )? SC |k= DEPOSITA (id= ID )? SC |k= RICARICA SC |k= FERMA SC |k= RIPETI n= INT LBRACE b= blocco RBRACE ( SC )? |k= MENTRE c= condizione LBRACE b= blocco RBRACE ( SC )? |s2= istruzioneSe ( SC )? );
    public final MissionGrammarParser.istruzione_return istruzione() throws RecognitionException {
        MissionGrammarParser.istruzione_return retval = new MissionGrammarParser.istruzione_return();
        retval.start = input.LT(1);


        Token k=null;
        Token n=null;
        Token s=null;
        Token id=null;
        List<Instr> b =null;

        Cond c =null;

        Instr s2 =null;


        try {
            // src/compilerPackage/MissionGrammar.g:70:3: (k= AVANZA (n= INT )? SC |k= RUOTA (s= DESTRA |s= SINISTRA ) SC |k= RACCOGLI (id= ID )? SC |k= DEPOSITA (id= ID )? SC |k= RICARICA SC |k= FERMA SC |k= RIPETI n= INT LBRACE b= blocco RBRACE ( SC )? |k= MENTRE c= condizione LBRACE b= blocco RBRACE ( SC )? |s2= istruzioneSe ( SC )? )
            int alt9=9;
            switch ( input.LA(1) ) {
            case AVANZA:
                {
                alt9=1;
                }
                break;
            case RUOTA:
                {
                alt9=2;
                }
                break;
            case RACCOGLI:
                {
                alt9=3;
                }
                break;
            case DEPOSITA:
                {
                alt9=4;
                }
                break;
            case RICARICA:
                {
                alt9=5;
                }
                break;
            case FERMA:
                {
                alt9=6;
                }
                break;
            case RIPETI:
                {
                alt9=7;
                }
                break;
            case MENTRE:
                {
                alt9=8;
                }
                break;
            case SE:
                {
                alt9=9;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;

            }

            switch (alt9) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:70:5: k= AVANZA (n= INT )? SC
                    {
                    k=(Token)match(input,AVANZA,FOLLOW_AVANZA_in_istruzione157); 

                    // src/compilerPackage/MissionGrammar.g:70:14: (n= INT )?
                    int alt2=2;
                    int LA2_0 = input.LA(1);

                    if ( (LA2_0==INT) ) {
                        alt2=1;
                    }
                    switch (alt2) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:70:15: n= INT
                            {
                            n=(Token)match(input,INT,FOLLOW_INT_in_istruzione162); 

                            }
                            break;

                    }


                    match(input,SC,FOLLOW_SC_in_istruzione166); 

                     retval.ins = mc.avanza(k, n); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MissionGrammar.g:71:5: k= RUOTA (s= DESTRA |s= SINISTRA ) SC
                    {
                    k=(Token)match(input,RUOTA,FOLLOW_RUOTA_in_istruzione195); 

                    // src/compilerPackage/MissionGrammar.g:71:13: (s= DESTRA |s= SINISTRA )
                    int alt3=2;
                    int LA3_0 = input.LA(1);

                    if ( (LA3_0==DESTRA) ) {
                        alt3=1;
                    }
                    else if ( (LA3_0==SINISTRA) ) {
                        alt3=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 3, 0, input);

                        throw nvae;

                    }
                    switch (alt3) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:71:14: s= DESTRA
                            {
                            s=(Token)match(input,DESTRA,FOLLOW_DESTRA_in_istruzione200); 

                            }
                            break;
                        case 2 :
                            // src/compilerPackage/MissionGrammar.g:71:25: s= SINISTRA
                            {
                            s=(Token)match(input,SINISTRA,FOLLOW_SINISTRA_in_istruzione206); 

                            }
                            break;

                    }


                    match(input,SC,FOLLOW_SC_in_istruzione209); 

                     retval.ins = mc.ruota(k, s); 

                    }
                    break;
                case 3 :
                    // src/compilerPackage/MissionGrammar.g:72:5: k= RACCOGLI (id= ID )? SC
                    {
                    k=(Token)match(input,RACCOGLI,FOLLOW_RACCOGLI_in_istruzione224); 

                    // src/compilerPackage/MissionGrammar.g:72:16: (id= ID )?
                    int alt4=2;
                    int LA4_0 = input.LA(1);

                    if ( (LA4_0==ID) ) {
                        alt4=1;
                    }
                    switch (alt4) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:72:17: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_istruzione229); 

                            }
                            break;

                    }


                    match(input,SC,FOLLOW_SC_in_istruzione233); 

                     retval.ins = mc.raccogli(k, id); 

                    }
                    break;
                case 4 :
                    // src/compilerPackage/MissionGrammar.g:73:5: k= DEPOSITA (id= ID )? SC
                    {
                    k=(Token)match(input,DEPOSITA,FOLLOW_DEPOSITA_in_istruzione260); 

                    // src/compilerPackage/MissionGrammar.g:73:16: (id= ID )?
                    int alt5=2;
                    int LA5_0 = input.LA(1);

                    if ( (LA5_0==ID) ) {
                        alt5=1;
                    }
                    switch (alt5) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:73:17: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_istruzione265); 

                            }
                            break;

                    }


                    match(input,SC,FOLLOW_SC_in_istruzione269); 

                     retval.ins = mc.deposita(k, id); 

                    }
                    break;
                case 5 :
                    // src/compilerPackage/MissionGrammar.g:74:5: k= RICARICA SC
                    {
                    k=(Token)match(input,RICARICA,FOLLOW_RICARICA_in_istruzione296); 

                    match(input,SC,FOLLOW_SC_in_istruzione298); 

                     retval.ins = mc.ricarica(k); 

                    }
                    break;
                case 6 :
                    // src/compilerPackage/MissionGrammar.g:75:5: k= FERMA SC
                    {
                    k=(Token)match(input,FERMA,FOLLOW_FERMA_in_istruzione334); 

                    match(input,SC,FOLLOW_SC_in_istruzione336); 

                     retval.ins = mc.ferma(k); 

                    }
                    break;
                case 7 :
                    // src/compilerPackage/MissionGrammar.g:76:5: k= RIPETI n= INT LBRACE b= blocco RBRACE ( SC )?
                    {
                    k=(Token)match(input,RIPETI,FOLLOW_RIPETI_in_istruzione375); 

                    n=(Token)match(input,INT,FOLLOW_INT_in_istruzione379); 

                    match(input,LBRACE,FOLLOW_LBRACE_in_istruzione381); 

                    pushFollow(FOLLOW_blocco_in_istruzione385);
                    b=blocco();

                    state._fsp--;


                    match(input,RBRACE,FOLLOW_RBRACE_in_istruzione387); 

                    // src/compilerPackage/MissionGrammar.g:76:43: ( SC )?
                    int alt6=2;
                    int LA6_0 = input.LA(1);

                    if ( (LA6_0==SC) ) {
                        alt6=1;
                    }
                    switch (alt6) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:76:43: SC
                            {
                            match(input,SC,FOLLOW_SC_in_istruzione389); 

                            }
                            break;

                    }


                     retval.ins = mc.ripeti(k, n, b); 

                    }
                    break;
                case 8 :
                    // src/compilerPackage/MissionGrammar.g:78:5: k= MENTRE c= condizione LBRACE b= blocco RBRACE ( SC )?
                    {
                    k=(Token)match(input,MENTRE,FOLLOW_MENTRE_in_istruzione444); 

                    pushFollow(FOLLOW_condizione_in_istruzione448);
                    c=condizione();

                    state._fsp--;


                    match(input,LBRACE,FOLLOW_LBRACE_in_istruzione450); 

                    pushFollow(FOLLOW_blocco_in_istruzione454);
                    b=blocco();

                    state._fsp--;


                    match(input,RBRACE,FOLLOW_RBRACE_in_istruzione456); 

                    // src/compilerPackage/MissionGrammar.g:78:50: ( SC )?
                    int alt7=2;
                    int LA7_0 = input.LA(1);

                    if ( (LA7_0==SC) ) {
                        alt7=1;
                    }
                    switch (alt7) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:78:50: SC
                            {
                            match(input,SC,FOLLOW_SC_in_istruzione458); 

                            }
                            break;

                    }


                     retval.ins = mc.mentre(k, c, b); 

                    }
                    break;
                case 9 :
                    // src/compilerPackage/MissionGrammar.g:80:5: s2= istruzioneSe ( SC )?
                    {
                    pushFollow(FOLLOW_istruzioneSe_in_istruzione513);
                    s2=istruzioneSe();

                    state._fsp--;


                    // src/compilerPackage/MissionGrammar.g:80:21: ( SC )?
                    int alt8=2;
                    int LA8_0 = input.LA(1);

                    if ( (LA8_0==SC) ) {
                        alt8=1;
                    }
                    switch (alt8) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:80:21: SC
                            {
                            match(input,SC,FOLLOW_SC_in_istruzione515); 

                            }
                            break;

                    }


                     retval.ins = s2; 

                    }
                    break;

            }
            retval.stop = input.LT(-1);


        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return retval;
    }
    // $ANTLR end "istruzione"



    // $ANTLR start "istruzioneSe"
    // src/compilerPackage/MissionGrammar.g:84:1: istruzioneSe returns [Instr ins] : k= SE c= condizione LBRACE t= blocco RBRACE ( ALTRIMENTI ( LBRACE e= blocco RBRACE |s= istruzioneSe ) )? ;
    public final Instr istruzioneSe() throws RecognitionException {
        Instr ins = null;


        Token k=null;
        Cond c =null;

        List<Instr> t =null;

        List<Instr> e =null;

        Instr s =null;


         List<Instr> other = null; 
        try {
            // src/compilerPackage/MissionGrammar.g:86:3: (k= SE c= condizione LBRACE t= blocco RBRACE ( ALTRIMENTI ( LBRACE e= blocco RBRACE |s= istruzioneSe ) )? )
            // src/compilerPackage/MissionGrammar.g:86:5: k= SE c= condizione LBRACE t= blocco RBRACE ( ALTRIMENTI ( LBRACE e= blocco RBRACE |s= istruzioneSe ) )?
            {
            k=(Token)match(input,SE,FOLLOW_SE_in_istruzioneSe563); 

            pushFollow(FOLLOW_condizione_in_istruzioneSe567);
            c=condizione();

            state._fsp--;


            match(input,LBRACE,FOLLOW_LBRACE_in_istruzioneSe569); 

            pushFollow(FOLLOW_blocco_in_istruzioneSe573);
            t=blocco();

            state._fsp--;


            match(input,RBRACE,FOLLOW_RBRACE_in_istruzioneSe575); 

            // src/compilerPackage/MissionGrammar.g:87:5: ( ALTRIMENTI ( LBRACE e= blocco RBRACE |s= istruzioneSe ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==ALTRIMENTI) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:87:7: ALTRIMENTI ( LBRACE e= blocco RBRACE |s= istruzioneSe )
                    {
                    match(input,ALTRIMENTI,FOLLOW_ALTRIMENTI_in_istruzioneSe583); 

                    // src/compilerPackage/MissionGrammar.g:88:7: ( LBRACE e= blocco RBRACE |s= istruzioneSe )
                    int alt10=2;
                    int LA10_0 = input.LA(1);

                    if ( (LA10_0==LBRACE) ) {
                        alt10=1;
                    }
                    else if ( (LA10_0==SE) ) {
                        alt10=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 10, 0, input);

                        throw nvae;

                    }
                    switch (alt10) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:88:9: LBRACE e= blocco RBRACE
                            {
                            match(input,LBRACE,FOLLOW_LBRACE_in_istruzioneSe593); 

                            pushFollow(FOLLOW_blocco_in_istruzioneSe597);
                            e=blocco();

                            state._fsp--;


                            match(input,RBRACE,FOLLOW_RBRACE_in_istruzioneSe599); 

                             other = e; 

                            }
                            break;
                        case 2 :
                            // src/compilerPackage/MissionGrammar.g:89:9: s= istruzioneSe
                            {
                            pushFollow(FOLLOW_istruzioneSe_in_istruzioneSe626);
                            s=istruzioneSe();

                            state._fsp--;


                             other = new ArrayList<Instr>(); other.add(s); 

                            }
                            break;

                    }


                    }
                    break;

            }


             ins = mc.se(k, c, t, other); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ins;
    }
    // $ANTLR end "istruzioneSe"



    // $ANTLR start "condizione"
    // src/compilerPackage/MissionGrammar.g:98:1: condizione returns [Cond c] : a= condE ( O b= condE )* ;
    public final Cond condizione() throws RecognitionException {
        Cond c = null;


        Cond a =null;

        Cond b =null;


        try {
            // src/compilerPackage/MissionGrammar.g:99:3: (a= condE ( O b= condE )* )
            // src/compilerPackage/MissionGrammar.g:99:5: a= condE ( O b= condE )*
            {
            pushFollow(FOLLOW_condE_in_condizione692);
            a=condE();

            state._fsp--;


             c = a; 

            // src/compilerPackage/MissionGrammar.g:99:28: ( O b= condE )*
            loop12:
            do {
                int alt12=2;
                int LA12_0 = input.LA(1);

                if ( (LA12_0==O) ) {
                    alt12=1;
                }


                switch (alt12) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:99:30: O b= condE
            	    {
            	    match(input,O,FOLLOW_O_in_condizione698); 

            	    pushFollow(FOLLOW_condE_in_condizione702);
            	    b=condE();

            	    state._fsp--;


            	     c = new Or(c, b); 

            	    }
            	    break;

            	default :
            	    break loop12;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return c;
    }
    // $ANTLR end "condizione"



    // $ANTLR start "condE"
    // src/compilerPackage/MissionGrammar.g:102:1: condE returns [Cond c] : a= condNon ( E b= condNon )* ;
    public final Cond condE() throws RecognitionException {
        Cond c = null;


        Cond a =null;

        Cond b =null;


        try {
            // src/compilerPackage/MissionGrammar.g:103:3: (a= condNon ( E b= condNon )* )
            // src/compilerPackage/MissionGrammar.g:103:5: a= condNon ( E b= condNon )*
            {
            pushFollow(FOLLOW_condNon_in_condE726);
            a=condNon();

            state._fsp--;


             c = a; 

            // src/compilerPackage/MissionGrammar.g:103:30: ( E b= condNon )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==E) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:103:32: E b= condNon
            	    {
            	    match(input,E,FOLLOW_E_in_condE732); 

            	    pushFollow(FOLLOW_condNon_in_condE736);
            	    b=condNon();

            	    state._fsp--;


            	     c = new And(c, b); 

            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return c;
    }
    // $ANTLR end "condE"



    // $ANTLR start "condNon"
    // src/compilerPackage/MissionGrammar.g:106:1: condNon returns [Cond c] : ( NON a= condNon |b= condAtomo );
    public final Cond condNon() throws RecognitionException {
        Cond c = null;


        Cond a =null;

        Cond b =null;


        try {
            // src/compilerPackage/MissionGrammar.g:107:3: ( NON a= condNon |b= condAtomo )
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==NON) ) {
                alt14=1;
            }
            else if ( ((LA14_0 >= BATTERIA && LA14_0 <= CARICO)||LA14_0==INT||(LA14_0 >= LIBERO && LA14_0 <= LPAREN)||LA14_0==OSTACOLO||LA14_0==PESO||LA14_0==PORTATA||LA14_0==RIMASTI||LA14_0==RIVOLTO||LA14_0==SU||LA14_0==TRASPORTA) ) {
                alt14=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;

            }
            switch (alt14) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:107:5: NON a= condNon
                    {
                    match(input,NON,FOLLOW_NON_in_condNon758); 

                    pushFollow(FOLLOW_condNon_in_condNon762);
                    a=condNon();

                    state._fsp--;


                     c = new Not(a); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MissionGrammar.g:108:5: b= condAtomo
                    {
                    pushFollow(FOLLOW_condAtomo_in_condNon778);
                    b=condAtomo();

                    state._fsp--;


                     c = b; 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return c;
    }
    // $ANTLR end "condNon"



    // $ANTLR start "condAtomo"
    // src/compilerPackage/MissionGrammar.g:111:1: condAtomo returns [Cond c] : ( OSTACOLO | LIBERO | SU PACCO (id= ID )? | SU CONSEGNA (id= ID )? | SU RICARICA | TRASPORTA (id= ID )? | RIVOLTO d= direzione |l= espr op= confronto r= espr | LPAREN x= condizione RPAREN );
    public final Cond condAtomo() throws RecognitionException {
        Cond c = null;


        Token id=null;
        MissionGrammarParser.direzione_return d =null;

        Expr l =null;

        Token op =null;

        Expr r =null;

        Cond x =null;


        try {
            // src/compilerPackage/MissionGrammar.g:112:3: ( OSTACOLO | LIBERO | SU PACCO (id= ID )? | SU CONSEGNA (id= ID )? | SU RICARICA | TRASPORTA (id= ID )? | RIVOLTO d= direzione |l= espr op= confronto r= espr | LPAREN x= condizione RPAREN )
            int alt18=9;
            switch ( input.LA(1) ) {
            case OSTACOLO:
                {
                alt18=1;
                }
                break;
            case LIBERO:
                {
                alt18=2;
                }
                break;
            case SU:
                {
                switch ( input.LA(2) ) {
                case PACCO:
                    {
                    alt18=3;
                    }
                    break;
                case CONSEGNA:
                    {
                    alt18=4;
                    }
                    break;
                case RICARICA:
                    {
                    alt18=5;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 18, 3, input);

                    throw nvae;

                }

                }
                break;
            case TRASPORTA:
                {
                alt18=6;
                }
                break;
            case RIVOLTO:
                {
                alt18=7;
                }
                break;
            case BATTERIA:
            case CARICO:
            case INT:
            case PESO:
            case PORTATA:
            case RIMASTI:
                {
                alt18=8;
                }
                break;
            case LPAREN:
                {
                alt18=9;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;

            }

            switch (alt18) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:112:5: OSTACOLO
                    {
                    match(input,OSTACOLO,FOLLOW_OSTACOLO_in_condAtomo805); 

                     c = mc.sensor(Sensor.OSTACOLO, null); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MissionGrammar.g:113:5: LIBERO
                    {
                    match(input,LIBERO,FOLLOW_LIBERO_in_condAtomo844); 

                     c = mc.sensor(Sensor.LIBERO, null); 

                    }
                    break;
                case 3 :
                    // src/compilerPackage/MissionGrammar.g:114:5: SU PACCO (id= ID )?
                    {
                    match(input,SU,FOLLOW_SU_in_condAtomo885); 

                    match(input,PACCO,FOLLOW_PACCO_in_condAtomo887); 

                    // src/compilerPackage/MissionGrammar.g:114:14: (id= ID )?
                    int alt15=2;
                    int LA15_0 = input.LA(1);

                    if ( (LA15_0==ID) ) {
                        alt15=1;
                    }
                    switch (alt15) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:114:15: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_condAtomo892); 

                            }
                            break;

                    }


                     c = mc.sensor(Sensor.SU_PACCO, mc.parcel(id)); 

                    }
                    break;
                case 4 :
                    // src/compilerPackage/MissionGrammar.g:115:5: SU CONSEGNA (id= ID )?
                    {
                    match(input,SU,FOLLOW_SU_in_condAtomo924); 

                    match(input,CONSEGNA,FOLLOW_CONSEGNA_in_condAtomo926); 

                    // src/compilerPackage/MissionGrammar.g:115:17: (id= ID )?
                    int alt16=2;
                    int LA16_0 = input.LA(1);

                    if ( (LA16_0==ID) ) {
                        alt16=1;
                    }
                    switch (alt16) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:115:18: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_condAtomo931); 

                            }
                            break;

                    }


                     c = mc.sensor(Sensor.SU_CONSEGNA, mc.delivery(id)); 

                    }
                    break;
                case 5 :
                    // src/compilerPackage/MissionGrammar.g:116:5: SU RICARICA
                    {
                    match(input,SU,FOLLOW_SU_in_condAtomo960); 

                    match(input,RICARICA,FOLLOW_RICARICA_in_condAtomo962); 

                     c = mc.sensor(Sensor.SU_RICARICA, null); 

                    }
                    break;
                case 6 :
                    // src/compilerPackage/MissionGrammar.g:117:5: TRASPORTA (id= ID )?
                    {
                    match(input,TRASPORTA,FOLLOW_TRASPORTA_in_condAtomo998); 

                    // src/compilerPackage/MissionGrammar.g:117:15: (id= ID )?
                    int alt17=2;
                    int LA17_0 = input.LA(1);

                    if ( (LA17_0==ID) ) {
                        alt17=1;
                    }
                    switch (alt17) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:117:16: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_condAtomo1003); 

                            }
                            break;

                    }


                     c = mc.sensor(Sensor.TRASPORTA, mc.parcel(id)); 

                    }
                    break;
                case 7 :
                    // src/compilerPackage/MissionGrammar.g:118:5: RIVOLTO d= direzione
                    {
                    match(input,RIVOLTO,FOLLOW_RIVOLTO_in_condAtomo1034); 

                    pushFollow(FOLLOW_direzione_in_condAtomo1038);
                    d=direzione();

                    state._fsp--;


                     c = mc.sensor(Sensor.RIVOLTO, (d!=null?input.toString(d.start,d.stop):null)); 

                    }
                    break;
                case 8 :
                    // src/compilerPackage/MissionGrammar.g:119:5: l= espr op= confronto r= espr
                    {
                    pushFollow(FOLLOW_espr_in_condAtomo1068);
                    l=espr();

                    state._fsp--;


                    pushFollow(FOLLOW_confronto_in_condAtomo1072);
                    op=confronto();

                    state._fsp--;


                    pushFollow(FOLLOW_espr_in_condAtomo1076);
                    r=espr();

                    state._fsp--;


                     c = mc.compare(l, op, r); 

                    }
                    break;
                case 9 :
                    // src/compilerPackage/MissionGrammar.g:120:5: LPAREN x= condizione RPAREN
                    {
                    match(input,LPAREN,FOLLOW_LPAREN_in_condAtomo1097); 

                    pushFollow(FOLLOW_condizione_in_condAtomo1101);
                    x=condizione();

                    state._fsp--;


                    match(input,RPAREN,FOLLOW_RPAREN_in_condAtomo1103); 

                     c = x; 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return c;
    }
    // $ANTLR end "condAtomo"



    // $ANTLR start "confronto"
    // src/compilerPackage/MissionGrammar.g:123:1: confronto returns [Token tk] : (t= LT |t= LE |t= GT |t= GE |t= EQ |t= NE ) ;
    public final Token confronto() throws RecognitionException {
        Token tk = null;


        Token t=null;

        try {
            // src/compilerPackage/MissionGrammar.g:124:3: ( (t= LT |t= LE |t= GT |t= GE |t= EQ |t= NE ) )
            // src/compilerPackage/MissionGrammar.g:124:5: (t= LT |t= LE |t= GT |t= GE |t= EQ |t= NE )
            {
            // src/compilerPackage/MissionGrammar.g:124:5: (t= LT |t= LE |t= GT |t= GE |t= EQ |t= NE )
            int alt19=6;
            switch ( input.LA(1) ) {
            case LT:
                {
                alt19=1;
                }
                break;
            case LE:
                {
                alt19=2;
                }
                break;
            case GT:
                {
                alt19=3;
                }
                break;
            case GE:
                {
                alt19=4;
                }
                break;
            case EQ:
                {
                alt19=5;
                }
                break;
            case NE:
                {
                alt19=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;

            }

            switch (alt19) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:124:6: t= LT
                    {
                    t=(Token)match(input,LT,FOLLOW_LT_in_confronto1138); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MissionGrammar.g:124:13: t= LE
                    {
                    t=(Token)match(input,LE,FOLLOW_LE_in_confronto1144); 

                    }
                    break;
                case 3 :
                    // src/compilerPackage/MissionGrammar.g:124:20: t= GT
                    {
                    t=(Token)match(input,GT,FOLLOW_GT_in_confronto1150); 

                    }
                    break;
                case 4 :
                    // src/compilerPackage/MissionGrammar.g:124:27: t= GE
                    {
                    t=(Token)match(input,GE,FOLLOW_GE_in_confronto1156); 

                    }
                    break;
                case 5 :
                    // src/compilerPackage/MissionGrammar.g:124:34: t= EQ
                    {
                    t=(Token)match(input,EQ,FOLLOW_EQ_in_confronto1162); 

                    }
                    break;
                case 6 :
                    // src/compilerPackage/MissionGrammar.g:124:41: t= NE
                    {
                    t=(Token)match(input,NE,FOLLOW_NE_in_confronto1168); 

                    }
                    break;

            }


             tk = t; 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return tk;
    }
    // $ANTLR end "confronto"


    public static class direzione_return extends ParserRuleReturnScope {
    };


    // $ANTLR start "direzione"
    // src/compilerPackage/MissionGrammar.g:127:1: direzione : ( NORD | SUD | EST | OVEST );
    public final MissionGrammarParser.direzione_return direzione() throws RecognitionException {
        MissionGrammarParser.direzione_return retval = new MissionGrammarParser.direzione_return();
        retval.start = input.LT(1);


        try {
            // src/compilerPackage/MissionGrammar.g:128:3: ( NORD | SUD | EST | OVEST )
            // src/compilerPackage/MissionGrammar.g:
            {
            if ( input.LA(1)==EST||input.LA(1)==NORD||input.LA(1)==OVEST||input.LA(1)==SUD ) {
                input.consume();
                state.errorRecovery=false;
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                throw mse;
            }


            }

            retval.stop = input.LT(-1);


        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return retval;
    }
    // $ANTLR end "direzione"



    // $ANTLR start "espr"
    // src/compilerPackage/MissionGrammar.g:133:1: espr returns [Expr e] : a= termine ( PLUS b= termine | MINUS b= termine )* ;
    public final Expr espr() throws RecognitionException {
        Expr e = null;


        Expr a =null;

        Expr b =null;


        try {
            // src/compilerPackage/MissionGrammar.g:134:3: (a= termine ( PLUS b= termine | MINUS b= termine )* )
            // src/compilerPackage/MissionGrammar.g:134:5: a= termine ( PLUS b= termine | MINUS b= termine )*
            {
            pushFollow(FOLLOW_termine_in_espr1217);
            a=termine();

            state._fsp--;


             e = a; 

            // src/compilerPackage/MissionGrammar.g:135:5: ( PLUS b= termine | MINUS b= termine )*
            loop20:
            do {
                int alt20=3;
                int LA20_0 = input.LA(1);

                if ( (LA20_0==PLUS) ) {
                    alt20=1;
                }
                else if ( (LA20_0==MINUS) ) {
                    alt20=2;
                }


                switch (alt20) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:135:7: PLUS b= termine
            	    {
            	    match(input,PLUS,FOLLOW_PLUS_in_espr1227); 

            	    pushFollow(FOLLOW_termine_in_espr1231);
            	    b=termine();

            	    state._fsp--;


            	     e = new BinOp(e, true, b); 

            	    }
            	    break;
            	case 2 :
            	    // src/compilerPackage/MissionGrammar.g:136:7: MINUS b= termine
            	    {
            	    match(input,MINUS,FOLLOW_MINUS_in_espr1242); 

            	    pushFollow(FOLLOW_termine_in_espr1246);
            	    b=termine();

            	    state._fsp--;


            	     e = new BinOp(e, false, b); 

            	    }
            	    break;

            	default :
            	    break loop20;
                }
            } while (true);


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return e;
    }
    // $ANTLR end "espr"



    // $ANTLR start "termine"
    // src/compilerPackage/MissionGrammar.g:140:1: termine returns [Expr e] : (n= INT | BATTERIA | CARICO | PORTATA | RIMASTI | PESO (id= ID )? );
    public final Expr termine() throws RecognitionException {
        Expr e = null;


        Token n=null;
        Token id=null;

        try {
            // src/compilerPackage/MissionGrammar.g:141:3: (n= INT | BATTERIA | CARICO | PORTATA | RIMASTI | PESO (id= ID )? )
            int alt22=6;
            switch ( input.LA(1) ) {
            case INT:
                {
                alt22=1;
                }
                break;
            case BATTERIA:
                {
                alt22=2;
                }
                break;
            case CARICO:
                {
                alt22=3;
                }
                break;
            case PORTATA:
                {
                alt22=4;
                }
                break;
            case RIMASTI:
                {
                alt22=5;
                }
                break;
            case PESO:
                {
                alt22=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 22, 0, input);

                throw nvae;

            }

            switch (alt22) {
                case 1 :
                    // src/compilerPackage/MissionGrammar.g:141:5: n= INT
                    {
                    n=(Token)match(input,INT,FOLLOW_INT_in_termine1274); 

                     e = mc.number(n); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MissionGrammar.g:142:5: BATTERIA
                    {
                    match(input,BATTERIA,FOLLOW_BATTERIA_in_termine1298); 

                     e = new Read(Quantity.BATTERIA, null); 

                    }
                    break;
                case 3 :
                    // src/compilerPackage/MissionGrammar.g:143:5: CARICO
                    {
                    match(input,CARICO,FOLLOW_CARICO_in_termine1319); 

                     e = new Read(Quantity.CARICO, null); 

                    }
                    break;
                case 4 :
                    // src/compilerPackage/MissionGrammar.g:144:5: PORTATA
                    {
                    match(input,PORTATA,FOLLOW_PORTATA_in_termine1342); 

                     e = new Read(Quantity.PORTATA, null); 

                    }
                    break;
                case 5 :
                    // src/compilerPackage/MissionGrammar.g:145:5: RIMASTI
                    {
                    match(input,RIMASTI,FOLLOW_RIMASTI_in_termine1364); 

                     e = new Read(Quantity.RIMASTI, null); 

                    }
                    break;
                case 6 :
                    // src/compilerPackage/MissionGrammar.g:146:5: PESO (id= ID )?
                    {
                    match(input,PESO,FOLLOW_PESO_in_termine1386); 

                    // src/compilerPackage/MissionGrammar.g:146:10: (id= ID )?
                    int alt21=2;
                    int LA21_0 = input.LA(1);

                    if ( (LA21_0==ID) ) {
                        alt21=1;
                    }
                    switch (alt21) {
                        case 1 :
                            // src/compilerPackage/MissionGrammar.g:146:11: id= ID
                            {
                            id=(Token)match(input,ID,FOLLOW_ID_in_termine1391); 

                            }
                            break;

                    }


                     e = new Read(Quantity.PESO, mc.parcel(id)); 

                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return e;
    }
    // $ANTLR end "termine"

    // Delegated rules


 

    public static final BitSet FOLLOW_MISSIONE_in_missione73 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_ID_in_missione77 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_LBRACE_in_missione79 = new BitSet(new long[]{0x00014B8004010420L});
    public static final BitSet FOLLOW_blocco_in_missione83 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_RBRACE_in_missione85 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_EOF_in_missione87 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_istruzione_in_blocco121 = new BitSet(new long[]{0x00014A8004010422L});
    public static final BitSet FOLLOW_AVANZA_in_istruzione157 = new BitSet(new long[]{0x0000800000100000L});
    public static final BitSet FOLLOW_INT_in_istruzione162 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione166 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RUOTA_in_istruzione195 = new BitSet(new long[]{0x0002000000000800L});
    public static final BitSet FOLLOW_DESTRA_in_istruzione200 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SINISTRA_in_istruzione206 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione209 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RACCOGLI_in_istruzione224 = new BitSet(new long[]{0x0000800000080000L});
    public static final BitSet FOLLOW_ID_in_istruzione229 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione233 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_DEPOSITA_in_istruzione260 = new BitSet(new long[]{0x0000800000080000L});
    public static final BitSet FOLLOW_ID_in_istruzione265 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione269 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RICARICA_in_istruzione296 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione298 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_FERMA_in_istruzione334 = new BitSet(new long[]{0x0000800000000000L});
    public static final BitSet FOLLOW_SC_in_istruzione336 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RIPETI_in_istruzione375 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_INT_in_istruzione379 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_LBRACE_in_istruzione381 = new BitSet(new long[]{0x00014B8004010420L});
    public static final BitSet FOLLOW_blocco_in_istruzione385 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_RBRACE_in_istruzione387 = new BitSet(new long[]{0x0000800000000002L});
    public static final BitSet FOLLOW_SC_in_istruzione389 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_MENTRE_in_istruzione444 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condizione_in_istruzione448 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_LBRACE_in_istruzione450 = new BitSet(new long[]{0x00014B8004010420L});
    public static final BitSet FOLLOW_blocco_in_istruzione454 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_RBRACE_in_istruzione456 = new BitSet(new long[]{0x0000800000000002L});
    public static final BitSet FOLLOW_SC_in_istruzione458 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_istruzioneSe_in_istruzione513 = new BitSet(new long[]{0x0000800000000002L});
    public static final BitSet FOLLOW_SC_in_istruzione515 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_SE_in_istruzioneSe563 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condizione_in_istruzioneSe567 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_LBRACE_in_istruzioneSe569 = new BitSet(new long[]{0x00014B8004010420L});
    public static final BitSet FOLLOW_blocco_in_istruzioneSe573 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_RBRACE_in_istruzioneSe575 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_ALTRIMENTI_in_istruzioneSe583 = new BitSet(new long[]{0x0001000000200000L});
    public static final BitSet FOLLOW_LBRACE_in_istruzioneSe593 = new BitSet(new long[]{0x00014B8004010420L});
    public static final BitSet FOLLOW_blocco_in_istruzioneSe597 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_RBRACE_in_istruzioneSe599 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_istruzioneSe_in_istruzioneSe626 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_condE_in_condizione692 = new BitSet(new long[]{0x0000000100000002L});
    public static final BitSet FOLLOW_O_in_condizione698 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condE_in_condizione702 = new BitSet(new long[]{0x0000000100000002L});
    public static final BitSet FOLLOW_condNon_in_condE726 = new BitSet(new long[]{0x0000000000001002L});
    public static final BitSet FOLLOW_E_in_condE732 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condNon_in_condE736 = new BitSet(new long[]{0x0000000000001002L});
    public static final BitSet FOLLOW_NON_in_condNon758 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condNon_in_condNon762 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_condAtomo_in_condNon778 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_OSTACOLO_in_condAtomo805 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_LIBERO_in_condAtomo844 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_SU_in_condAtomo885 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_PACCO_in_condAtomo887 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_ID_in_condAtomo892 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_SU_in_condAtomo924 = new BitSet(new long[]{0x0000000000000200L});
    public static final BitSet FOLLOW_CONSEGNA_in_condAtomo926 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_ID_in_condAtomo931 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_SU_in_condAtomo960 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_RICARICA_in_condAtomo962 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_TRASPORTA_in_condAtomo998 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_ID_in_condAtomo1003 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RIVOLTO_in_condAtomo1034 = new BitSet(new long[]{0x0008000480008000L});
    public static final BitSet FOLLOW_direzione_in_condAtomo1038 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_espr_in_condAtomo1068 = new BitSet(new long[]{0x0000000022462000L});
    public static final BitSet FOLLOW_confronto_in_condAtomo1072 = new BitSet(new long[]{0x00000450001000C0L});
    public static final BitSet FOLLOW_espr_in_condAtomo1076 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_LPAREN_in_condAtomo1097 = new BitSet(new long[]{0x00141452419000C0L});
    public static final BitSet FOLLOW_condizione_in_condAtomo1101 = new BitSet(new long[]{0x0000200000000000L});
    public static final BitSet FOLLOW_RPAREN_in_condAtomo1103 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_LT_in_confronto1138 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_LE_in_confronto1144 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_GT_in_confronto1150 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_GE_in_confronto1156 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_EQ_in_confronto1162 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_NE_in_confronto1168 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_termine_in_espr1217 = new BitSet(new long[]{0x0000002008000002L});
    public static final BitSet FOLLOW_PLUS_in_espr1227 = new BitSet(new long[]{0x00000450001000C0L});
    public static final BitSet FOLLOW_termine_in_espr1231 = new BitSet(new long[]{0x0000002008000002L});
    public static final BitSet FOLLOW_MINUS_in_espr1242 = new BitSet(new long[]{0x00000450001000C0L});
    public static final BitSet FOLLOW_termine_in_espr1246 = new BitSet(new long[]{0x0000002008000002L});
    public static final BitSet FOLLOW_INT_in_termine1274 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_BATTERIA_in_termine1298 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_CARICO_in_termine1319 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_PORTATA_in_termine1342 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RIMASTI_in_termine1364 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_PESO_in_termine1386 = new BitSet(new long[]{0x0000000000080002L});
    public static final BitSet FOLLOW_ID_in_termine1391 = new BitSet(new long[]{0x0000000000000002L});

}