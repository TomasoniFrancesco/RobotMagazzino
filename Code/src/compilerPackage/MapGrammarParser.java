// $ANTLR 3.4 src/compilerPackage/MapGrammar.g 2026-12-10 10:03:01

package compilerPackage;
import modelPackage.*;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked"})
public class MapGrammarParser extends Parser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "ARROW", "BATTERIA", "COMMA", "COMMENT", "CONSEGNA", "DESTINAZIONE", "ERROR", "EST", "GRIGLIA", "ID", "IN", "INT", "LPAREN", "MAGAZZINO", "MURO", "NORD", "OSTACOLO", "OVEST", "PACCO", "PESO", "PORTATA", "RICARICA", "ROBOT", "RPAREN", "SC", "STRING", "SUD", "VERSO", "WS", "X"
    };

    public static final int EOF=-1;
    public static final int ARROW=4;
    public static final int BATTERIA=5;
    public static final int COMMA=6;
    public static final int COMMENT=7;
    public static final int CONSEGNA=8;
    public static final int DESTINAZIONE=9;
    public static final int ERROR=10;
    public static final int EST=11;
    public static final int GRIGLIA=12;
    public static final int ID=13;
    public static final int IN=14;
    public static final int INT=15;
    public static final int LPAREN=16;
    public static final int MAGAZZINO=17;
    public static final int MURO=18;
    public static final int NORD=19;
    public static final int OSTACOLO=20;
    public static final int OVEST=21;
    public static final int PACCO=22;
    public static final int PESO=23;
    public static final int PORTATA=24;
    public static final int RICARICA=25;
    public static final int ROBOT=26;
    public static final int RPAREN=27;
    public static final int SC=28;
    public static final int STRING=29;
    public static final int SUD=30;
    public static final int VERSO=31;
    public static final int WS=32;
    public static final int X=33;

    // delegates
    public Parser[] getDelegates() {
        return new Parser[] {};
    }

    // delegators


    public MapGrammarParser(TokenStream input) {
        this(input, new RecognizerSharedState());
    }
    public MapGrammarParser(TokenStream input, RecognizerSharedState state) {
        super(input, state);
    }

    public String[] getTokenNames() { return MapGrammarParser.tokenNames; }
    public String getGrammarFileName() { return "src/compilerPackage/MapGrammar.g"; }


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



    // $ANTLR start "mappa"
    // src/compilerPackage/MapGrammar.g:48:1: mappa returns [Warehouse w] : MAGAZZINO (s= STRING )? GRIGLIA wd= INT X ht= INT SC ( elemento )* EOF ;
    public final Warehouse mappa() throws RecognitionException {
        Warehouse w = null;


        Token s=null;
        Token wd=null;
        Token ht=null;

        try {
            // src/compilerPackage/MapGrammar.g:49:3: ( MAGAZZINO (s= STRING )? GRIGLIA wd= INT X ht= INT SC ( elemento )* EOF )
            // src/compilerPackage/MapGrammar.g:49:5: MAGAZZINO (s= STRING )? GRIGLIA wd= INT X ht= INT SC ( elemento )* EOF
            {
            match(input,MAGAZZINO,FOLLOW_MAGAZZINO_in_mappa73); 

            // src/compilerPackage/MapGrammar.g:49:15: (s= STRING )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==STRING) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // src/compilerPackage/MapGrammar.g:49:16: s= STRING
                    {
                    s=(Token)match(input,STRING,FOLLOW_STRING_in_mappa78); 

                    }
                    break;

            }


            match(input,GRIGLIA,FOLLOW_GRIGLIA_in_mappa82); 

            wd=(Token)match(input,INT,FOLLOW_INT_in_mappa86); 

            match(input,X,FOLLOW_X_in_mappa88); 

            ht=(Token)match(input,INT,FOLLOW_INT_in_mappa92); 

            match(input,SC,FOLLOW_SC_in_mappa94); 

             mb.grid(s, wd, ht); 

            // src/compilerPackage/MapGrammar.g:50:5: ( elemento )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==CONSEGNA||LA2_0==MURO||LA2_0==OSTACOLO||LA2_0==PACCO||(LA2_0 >= RICARICA && LA2_0 <= ROBOT)) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:50:5: elemento
            	    {
            	    pushFollow(FOLLOW_elemento_in_mappa104);
            	    elemento();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


            match(input,EOF,FOLLOW_EOF_in_mappa111); 

             w = mb.finish(); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return w;
    }
    // $ANTLR end "mappa"



    // $ANTLR start "elemento"
    // src/compilerPackage/MapGrammar.g:54:1: elemento : ( robot | ostacolo | muro | ricarica | consegna | pacco );
    public final void elemento() throws RecognitionException {
        try {
            // src/compilerPackage/MapGrammar.g:55:3: ( robot | ostacolo | muro | ricarica | consegna | pacco )
            int alt3=6;
            switch ( input.LA(1) ) {
            case ROBOT:
                {
                alt3=1;
                }
                break;
            case OSTACOLO:
                {
                alt3=2;
                }
                break;
            case MURO:
                {
                alt3=3;
                }
                break;
            case RICARICA:
                {
                alt3=4;
                }
                break;
            case CONSEGNA:
                {
                alt3=5;
                }
                break;
            case PACCO:
                {
                alt3=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;

            }

            switch (alt3) {
                case 1 :
                    // src/compilerPackage/MapGrammar.g:55:5: robot
                    {
                    pushFollow(FOLLOW_robot_in_elemento174);
                    robot();

                    state._fsp--;


                    }
                    break;
                case 2 :
                    // src/compilerPackage/MapGrammar.g:56:5: ostacolo
                    {
                    pushFollow(FOLLOW_ostacolo_in_elemento180);
                    ostacolo();

                    state._fsp--;


                    }
                    break;
                case 3 :
                    // src/compilerPackage/MapGrammar.g:57:5: muro
                    {
                    pushFollow(FOLLOW_muro_in_elemento186);
                    muro();

                    state._fsp--;


                    }
                    break;
                case 4 :
                    // src/compilerPackage/MapGrammar.g:58:5: ricarica
                    {
                    pushFollow(FOLLOW_ricarica_in_elemento192);
                    ricarica();

                    state._fsp--;


                    }
                    break;
                case 5 :
                    // src/compilerPackage/MapGrammar.g:59:5: consegna
                    {
                    pushFollow(FOLLOW_consegna_in_elemento198);
                    consegna();

                    state._fsp--;


                    }
                    break;
                case 6 :
                    // src/compilerPackage/MapGrammar.g:60:5: pacco
                    {
                    pushFollow(FOLLOW_pacco_in_elemento204);
                    pacco();

                    state._fsp--;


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
        return ;
    }
    // $ANTLR end "elemento"



    // $ANTLR start "robot"
    // src/compilerPackage/MapGrammar.g:64:1: robot : k= ROBOT id= ID IN p= posizione VERSO d= direzione BATTERIA b= INT PORTATA c= INT SC ;
    public final void robot() throws RecognitionException {
        Token k=null;
        Token id=null;
        Token b=null;
        Token c=null;
        MapGrammarParser.posizione_return p =null;

        Token d =null;


        try {
            // src/compilerPackage/MapGrammar.g:65:3: (k= ROBOT id= ID IN p= posizione VERSO d= direzione BATTERIA b= INT PORTATA c= INT SC )
            // src/compilerPackage/MapGrammar.g:65:5: k= ROBOT id= ID IN p= posizione VERSO d= direzione BATTERIA b= INT PORTATA c= INT SC
            {
            k=(Token)match(input,ROBOT,FOLLOW_ROBOT_in_robot220); 

            id=(Token)match(input,ID,FOLLOW_ID_in_robot224); 

            match(input,IN,FOLLOW_IN_in_robot226); 

            pushFollow(FOLLOW_posizione_in_robot230);
            p=posizione();

            state._fsp--;


            match(input,VERSO,FOLLOW_VERSO_in_robot232); 

            pushFollow(FOLLOW_direzione_in_robot236);
            d=direzione();

            state._fsp--;


            match(input,BATTERIA,FOLLOW_BATTERIA_in_robot238); 

            b=(Token)match(input,INT,FOLLOW_INT_in_robot242); 

            match(input,PORTATA,FOLLOW_PORTATA_in_robot244); 

            c=(Token)match(input,INT,FOLLOW_INT_in_robot248); 

            match(input,SC,FOLLOW_SC_in_robot250); 

             mb.robot(k, id, (p!=null?p.pos:null), (p!=null?p.tk:null), d, b, c); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "robot"



    // $ANTLR start "ostacolo"
    // src/compilerPackage/MapGrammar.g:70:1: ostacolo : OSTACOLO (p= posizione )+ SC ;
    public final void ostacolo() throws RecognitionException {
        MapGrammarParser.posizione_return p =null;


        try {
            // src/compilerPackage/MapGrammar.g:71:3: ( OSTACOLO (p= posizione )+ SC )
            // src/compilerPackage/MapGrammar.g:71:5: OSTACOLO (p= posizione )+ SC
            {
            match(input,OSTACOLO,FOLLOW_OSTACOLO_in_ostacolo272); 

            // src/compilerPackage/MapGrammar.g:71:14: (p= posizione )+
            int cnt4=0;
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==LPAREN) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:71:15: p= posizione
            	    {
            	    pushFollow(FOLLOW_posizione_in_ostacolo277);
            	    p=posizione();

            	    state._fsp--;


            	     mb.obstacle((p!=null?p.pos:null), (p!=null?p.tk:null)); 

            	    }
            	    break;

            	default :
            	    if ( cnt4 >= 1 ) break loop4;
                        EarlyExitException eee =
                            new EarlyExitException(4, input);
                        throw eee;
                }
                cnt4++;
            } while (true);


            match(input,SC,FOLLOW_SC_in_ostacolo283); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "ostacolo"



    // $ANTLR start "muro"
    // src/compilerPackage/MapGrammar.g:75:1: muro : MURO a= posizione ARROW b= posizione SC ;
    public final void muro() throws RecognitionException {
        MapGrammarParser.posizione_return a =null;

        MapGrammarParser.posizione_return b =null;


        try {
            // src/compilerPackage/MapGrammar.g:76:3: ( MURO a= posizione ARROW b= posizione SC )
            // src/compilerPackage/MapGrammar.g:76:5: MURO a= posizione ARROW b= posizione SC
            {
            match(input,MURO,FOLLOW_MURO_in_muro297); 

            pushFollow(FOLLOW_posizione_in_muro301);
            a=posizione();

            state._fsp--;


            match(input,ARROW,FOLLOW_ARROW_in_muro303); 

            pushFollow(FOLLOW_posizione_in_muro307);
            b=posizione();

            state._fsp--;


            match(input,SC,FOLLOW_SC_in_muro309); 

             mb.wall((a!=null?a.pos:null), (a!=null?a.tk:null), (b!=null?b.pos:null), (b!=null?b.tk:null)); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "muro"



    // $ANTLR start "ricarica"
    // src/compilerPackage/MapGrammar.g:80:1: ricarica : RICARICA (p= posizione )+ SC ;
    public final void ricarica() throws RecognitionException {
        MapGrammarParser.posizione_return p =null;


        try {
            // src/compilerPackage/MapGrammar.g:81:3: ( RICARICA (p= posizione )+ SC )
            // src/compilerPackage/MapGrammar.g:81:5: RICARICA (p= posizione )+ SC
            {
            match(input,RICARICA,FOLLOW_RICARICA_in_ricarica327); 

            // src/compilerPackage/MapGrammar.g:81:14: (p= posizione )+
            int cnt5=0;
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( (LA5_0==LPAREN) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:81:15: p= posizione
            	    {
            	    pushFollow(FOLLOW_posizione_in_ricarica332);
            	    p=posizione();

            	    state._fsp--;


            	     mb.station((p!=null?p.pos:null), (p!=null?p.tk:null)); 

            	    }
            	    break;

            	default :
            	    if ( cnt5 >= 1 ) break loop5;
                        EarlyExitException eee =
                            new EarlyExitException(5, input);
                        throw eee;
                }
                cnt5++;
            } while (true);


            match(input,SC,FOLLOW_SC_in_ricarica338); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "ricarica"



    // $ANTLR start "consegna"
    // src/compilerPackage/MapGrammar.g:85:1: consegna : CONSEGNA id= ID IN p= posizione SC ;
    public final void consegna() throws RecognitionException {
        Token id=null;
        MapGrammarParser.posizione_return p =null;


        try {
            // src/compilerPackage/MapGrammar.g:86:3: ( CONSEGNA id= ID IN p= posizione SC )
            // src/compilerPackage/MapGrammar.g:86:5: CONSEGNA id= ID IN p= posizione SC
            {
            match(input,CONSEGNA,FOLLOW_CONSEGNA_in_consegna352); 

            id=(Token)match(input,ID,FOLLOW_ID_in_consegna356); 

            match(input,IN,FOLLOW_IN_in_consegna358); 

            pushFollow(FOLLOW_posizione_in_consegna362);
            p=posizione();

            state._fsp--;


            match(input,SC,FOLLOW_SC_in_consegna364); 

             mb.delivery(id, (p!=null?p.pos:null), (p!=null?p.tk:null)); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "consegna"



    // $ANTLR start "pacco"
    // src/compilerPackage/MapGrammar.g:90:1: pacco : PACCO id= ID IN p= posizione PESO w= INT DESTINAZIONE d= ID SC ;
    public final void pacco() throws RecognitionException {
        Token id=null;
        Token w=null;
        Token d=null;
        MapGrammarParser.posizione_return p =null;


        try {
            // src/compilerPackage/MapGrammar.g:91:3: ( PACCO id= ID IN p= posizione PESO w= INT DESTINAZIONE d= ID SC )
            // src/compilerPackage/MapGrammar.g:91:5: PACCO id= ID IN p= posizione PESO w= INT DESTINAZIONE d= ID SC
            {
            match(input,PACCO,FOLLOW_PACCO_in_pacco382); 

            id=(Token)match(input,ID,FOLLOW_ID_in_pacco386); 

            match(input,IN,FOLLOW_IN_in_pacco388); 

            pushFollow(FOLLOW_posizione_in_pacco392);
            p=posizione();

            state._fsp--;


            match(input,PESO,FOLLOW_PESO_in_pacco394); 

            w=(Token)match(input,INT,FOLLOW_INT_in_pacco398); 

            match(input,DESTINAZIONE,FOLLOW_DESTINAZIONE_in_pacco400); 

            d=(Token)match(input,ID,FOLLOW_ID_in_pacco404); 

            match(input,SC,FOLLOW_SC_in_pacco406); 

             mb.parcel(id, (p!=null?p.pos:null), (p!=null?p.tk:null), w, d); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }

        finally {
        	// do for sure before leaving
        }
        return ;
    }
    // $ANTLR end "pacco"


    public static class posizione_return extends ParserRuleReturnScope {
        public Position pos;
        public Token tk;
    };


    // $ANTLR start "posizione"
    // src/compilerPackage/MapGrammar.g:95:1: posizione returns [Position pos, Token tk] : l= LPAREN a= INT COMMA b= INT RPAREN ;
    public final MapGrammarParser.posizione_return posizione() throws RecognitionException {
        MapGrammarParser.posizione_return retval = new MapGrammarParser.posizione_return();
        retval.start = input.LT(1);


        Token l=null;
        Token a=null;
        Token b=null;

        try {
            // src/compilerPackage/MapGrammar.g:96:3: (l= LPAREN a= INT COMMA b= INT RPAREN )
            // src/compilerPackage/MapGrammar.g:96:5: l= LPAREN a= INT COMMA b= INT RPAREN
            {
            l=(Token)match(input,LPAREN,FOLLOW_LPAREN_in_posizione433); 

            a=(Token)match(input,INT,FOLLOW_INT_in_posizione437); 

            match(input,COMMA,FOLLOW_COMMA_in_posizione439); 

            b=(Token)match(input,INT,FOLLOW_INT_in_posizione443); 

            match(input,RPAREN,FOLLOW_RPAREN_in_posizione445); 

             retval.tk = l; retval.pos = new Position(MapBuilder.num(a), MapBuilder.num(b)); 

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
    // $ANTLR end "posizione"



    // $ANTLR start "direzione"
    // src/compilerPackage/MapGrammar.g:99:1: direzione returns [Token tk] : (t= NORD |t= SUD |t= EST |t= OVEST ) ;
    public final Token direzione() throws RecognitionException {
        Token tk = null;


        Token t=null;

        try {
            // src/compilerPackage/MapGrammar.g:100:3: ( (t= NORD |t= SUD |t= EST |t= OVEST ) )
            // src/compilerPackage/MapGrammar.g:100:5: (t= NORD |t= SUD |t= EST |t= OVEST )
            {
            // src/compilerPackage/MapGrammar.g:100:5: (t= NORD |t= SUD |t= EST |t= OVEST )
            int alt6=4;
            switch ( input.LA(1) ) {
            case NORD:
                {
                alt6=1;
                }
                break;
            case SUD:
                {
                alt6=2;
                }
                break;
            case EST:
                {
                alt6=3;
                }
                break;
            case OVEST:
                {
                alt6=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;

            }

            switch (alt6) {
                case 1 :
                    // src/compilerPackage/MapGrammar.g:100:6: t= NORD
                    {
                    t=(Token)match(input,NORD,FOLLOW_NORD_in_direzione469); 

                    }
                    break;
                case 2 :
                    // src/compilerPackage/MapGrammar.g:100:15: t= SUD
                    {
                    t=(Token)match(input,SUD,FOLLOW_SUD_in_direzione475); 

                    }
                    break;
                case 3 :
                    // src/compilerPackage/MapGrammar.g:100:23: t= EST
                    {
                    t=(Token)match(input,EST,FOLLOW_EST_in_direzione481); 

                    }
                    break;
                case 4 :
                    // src/compilerPackage/MapGrammar.g:100:31: t= OVEST
                    {
                    t=(Token)match(input,OVEST,FOLLOW_OVEST_in_direzione487); 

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
    // $ANTLR end "direzione"

    // Delegated rules


 

    public static final BitSet FOLLOW_MAGAZZINO_in_mappa73 = new BitSet(new long[]{0x0000000020001000L});
    public static final BitSet FOLLOW_STRING_in_mappa78 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_GRIGLIA_in_mappa82 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_mappa86 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_X_in_mappa88 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_mappa92 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_SC_in_mappa94 = new BitSet(new long[]{0x0000000006540100L});
    public static final BitSet FOLLOW_elemento_in_mappa104 = new BitSet(new long[]{0x0000000006540100L});
    public static final BitSet FOLLOW_EOF_in_mappa111 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_robot_in_elemento174 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ostacolo_in_elemento180 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_muro_in_elemento186 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ricarica_in_elemento192 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_consegna_in_elemento198 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_pacco_in_elemento204 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_ROBOT_in_robot220 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_ID_in_robot224 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_IN_in_robot226 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_robot230 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_VERSO_in_robot232 = new BitSet(new long[]{0x0000000040280800L});
    public static final BitSet FOLLOW_direzione_in_robot236 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_BATTERIA_in_robot238 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_robot242 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_PORTATA_in_robot244 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_robot248 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_SC_in_robot250 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_OSTACOLO_in_ostacolo272 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_ostacolo277 = new BitSet(new long[]{0x0000000010010000L});
    public static final BitSet FOLLOW_SC_in_ostacolo283 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_MURO_in_muro297 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_muro301 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_ARROW_in_muro303 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_muro307 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_SC_in_muro309 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_RICARICA_in_ricarica327 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_ricarica332 = new BitSet(new long[]{0x0000000010010000L});
    public static final BitSet FOLLOW_SC_in_ricarica338 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_CONSEGNA_in_consegna352 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_ID_in_consegna356 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_IN_in_consegna358 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_consegna362 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_SC_in_consegna364 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_PACCO_in_pacco382 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_ID_in_pacco386 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_IN_in_pacco388 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_posizione_in_pacco392 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_PESO_in_pacco394 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_pacco398 = new BitSet(new long[]{0x0000000000000200L});
    public static final BitSet FOLLOW_DESTINAZIONE_in_pacco400 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_ID_in_pacco404 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_SC_in_pacco406 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_LPAREN_in_posizione433 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_posizione437 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_COMMA_in_posizione439 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_INT_in_posizione443 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_RPAREN_in_posizione445 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_NORD_in_direzione469 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_SUD_in_direzione475 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_EST_in_direzione481 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_OVEST_in_direzione487 = new BitSet(new long[]{0x0000000000000002L});

}