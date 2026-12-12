// $ANTLR 3.4 src/compilerPackage/MapGrammar.g 2026-12-10 10:03:01

package compilerPackage;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked"})
public class MapGrammarLexer extends Lexer {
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

      public SemanticHandler sh;

      public MapGrammarLexer(CharStream input, SemanticHandler sh) {
        this(input);
        this.sh = sh;
      }


    // delegates
    // delegators
    public Lexer[] getDelegates() {
        return new Lexer[] {};
    }

    public MapGrammarLexer() {} 
    public MapGrammarLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public MapGrammarLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);
    }
    public String getGrammarFileName() { return "src/compilerPackage/MapGrammar.g"; }

    // $ANTLR start "MAGAZZINO"
    public final void mMAGAZZINO() throws RecognitionException {
        try {
            int _type = MAGAZZINO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:106:14: ( 'magazzino' )
            // src/compilerPackage/MapGrammar.g:106:16: 'magazzino'
            {
            match("magazzino"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "MAGAZZINO"

    // $ANTLR start "GRIGLIA"
    public final void mGRIGLIA() throws RecognitionException {
        try {
            int _type = GRIGLIA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:107:14: ( 'griglia' )
            // src/compilerPackage/MapGrammar.g:107:16: 'griglia'
            {
            match("griglia"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "GRIGLIA"

    // $ANTLR start "ROBOT"
    public final void mROBOT() throws RecognitionException {
        try {
            int _type = ROBOT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:108:14: ( 'robot' )
            // src/compilerPackage/MapGrammar.g:108:16: 'robot'
            {
            match("robot"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "ROBOT"

    // $ANTLR start "IN"
    public final void mIN() throws RecognitionException {
        try {
            int _type = IN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:109:14: ( 'in' )
            // src/compilerPackage/MapGrammar.g:109:16: 'in'
            {
            match("in"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "IN"

    // $ANTLR start "VERSO"
    public final void mVERSO() throws RecognitionException {
        try {
            int _type = VERSO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:110:14: ( 'verso' )
            // src/compilerPackage/MapGrammar.g:110:16: 'verso'
            {
            match("verso"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "VERSO"

    // $ANTLR start "BATTERIA"
    public final void mBATTERIA() throws RecognitionException {
        try {
            int _type = BATTERIA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:111:14: ( 'batteria' )
            // src/compilerPackage/MapGrammar.g:111:16: 'batteria'
            {
            match("batteria"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "BATTERIA"

    // $ANTLR start "PORTATA"
    public final void mPORTATA() throws RecognitionException {
        try {
            int _type = PORTATA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:112:14: ( 'portata' )
            // src/compilerPackage/MapGrammar.g:112:16: 'portata'
            {
            match("portata"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "PORTATA"

    // $ANTLR start "OSTACOLO"
    public final void mOSTACOLO() throws RecognitionException {
        try {
            int _type = OSTACOLO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:113:14: ( 'ostacolo' )
            // src/compilerPackage/MapGrammar.g:113:16: 'ostacolo'
            {
            match("ostacolo"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "OSTACOLO"

    // $ANTLR start "MURO"
    public final void mMURO() throws RecognitionException {
        try {
            int _type = MURO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:114:14: ( 'muro' )
            // src/compilerPackage/MapGrammar.g:114:16: 'muro'
            {
            match("muro"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "MURO"

    // $ANTLR start "RICARICA"
    public final void mRICARICA() throws RecognitionException {
        try {
            int _type = RICARICA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:115:14: ( 'ricarica' )
            // src/compilerPackage/MapGrammar.g:115:16: 'ricarica'
            {
            match("ricarica"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RICARICA"

    // $ANTLR start "CONSEGNA"
    public final void mCONSEGNA() throws RecognitionException {
        try {
            int _type = CONSEGNA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:116:14: ( 'consegna' )
            // src/compilerPackage/MapGrammar.g:116:16: 'consegna'
            {
            match("consegna"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "CONSEGNA"

    // $ANTLR start "PACCO"
    public final void mPACCO() throws RecognitionException {
        try {
            int _type = PACCO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:117:14: ( 'pacco' )
            // src/compilerPackage/MapGrammar.g:117:16: 'pacco'
            {
            match("pacco"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "PACCO"

    // $ANTLR start "PESO"
    public final void mPESO() throws RecognitionException {
        try {
            int _type = PESO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:118:14: ( 'peso' )
            // src/compilerPackage/MapGrammar.g:118:16: 'peso'
            {
            match("peso"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "PESO"

    // $ANTLR start "DESTINAZIONE"
    public final void mDESTINAZIONE() throws RecognitionException {
        try {
            int _type = DESTINAZIONE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:119:14: ( 'destinazione' )
            // src/compilerPackage/MapGrammar.g:119:16: 'destinazione'
            {
            match("destinazione"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "DESTINAZIONE"

    // $ANTLR start "NORD"
    public final void mNORD() throws RecognitionException {
        try {
            int _type = NORD;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:120:14: ( 'nord' )
            // src/compilerPackage/MapGrammar.g:120:16: 'nord'
            {
            match("nord"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "NORD"

    // $ANTLR start "SUD"
    public final void mSUD() throws RecognitionException {
        try {
            int _type = SUD;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:121:14: ( 'sud' )
            // src/compilerPackage/MapGrammar.g:121:16: 'sud'
            {
            match("sud"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "SUD"

    // $ANTLR start "EST"
    public final void mEST() throws RecognitionException {
        try {
            int _type = EST;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:122:14: ( 'est' )
            // src/compilerPackage/MapGrammar.g:122:16: 'est'
            {
            match("est"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "EST"

    // $ANTLR start "OVEST"
    public final void mOVEST() throws RecognitionException {
        try {
            int _type = OVEST;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:123:14: ( 'ovest' )
            // src/compilerPackage/MapGrammar.g:123:16: 'ovest'
            {
            match("ovest"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "OVEST"

    // $ANTLR start "X"
    public final void mX() throws RecognitionException {
        try {
            int _type = X;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:124:14: ( 'x' )
            // src/compilerPackage/MapGrammar.g:124:16: 'x'
            {
            match('x'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "X"

    // $ANTLR start "ARROW"
    public final void mARROW() throws RecognitionException {
        try {
            int _type = ARROW;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:126:8: ( '->' )
            // src/compilerPackage/MapGrammar.g:126:10: '->'
            {
            match("->"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "ARROW"

    // $ANTLR start "LPAREN"
    public final void mLPAREN() throws RecognitionException {
        try {
            int _type = LPAREN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:127:8: ( '(' )
            // src/compilerPackage/MapGrammar.g:127:10: '('
            {
            match('('); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "LPAREN"

    // $ANTLR start "RPAREN"
    public final void mRPAREN() throws RecognitionException {
        try {
            int _type = RPAREN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:128:8: ( ')' )
            // src/compilerPackage/MapGrammar.g:128:10: ')'
            {
            match(')'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RPAREN"

    // $ANTLR start "COMMA"
    public final void mCOMMA() throws RecognitionException {
        try {
            int _type = COMMA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:129:8: ( ',' )
            // src/compilerPackage/MapGrammar.g:129:10: ','
            {
            match(','); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "COMMA"

    // $ANTLR start "SC"
    public final void mSC() throws RecognitionException {
        try {
            int _type = SC;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:130:8: ( ';' )
            // src/compilerPackage/MapGrammar.g:130:10: ';'
            {
            match(';'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "SC"

    // $ANTLR start "INT"
    public final void mINT() throws RecognitionException {
        try {
            int _type = INT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:132:8: ( ( '0' .. '9' )+ )
            // src/compilerPackage/MapGrammar.g:132:10: ( '0' .. '9' )+
            {
            // src/compilerPackage/MapGrammar.g:132:10: ( '0' .. '9' )+
            int cnt1=0;
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( ((LA1_0 >= '0' && LA1_0 <= '9')) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:
            	    {
            	    if ( (input.LA(1) >= '0' && input.LA(1) <= '9') ) {
            	        input.consume();
            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;
            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt1 >= 1 ) break loop1;
                        EarlyExitException eee =
                            new EarlyExitException(1, input);
                        throw eee;
                }
                cnt1++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "INT"

    // $ANTLR start "ID"
    public final void mID() throws RecognitionException {
        try {
            int _type = ID;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:133:8: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )* )
            // src/compilerPackage/MapGrammar.g:133:10: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            {
            if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
                input.consume();
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;
            }


            // src/compilerPackage/MapGrammar.g:133:38: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0 >= '0' && LA2_0 <= '9')||(LA2_0 >= 'A' && LA2_0 <= 'Z')||LA2_0=='_'||(LA2_0 >= 'a' && LA2_0 <= 'z')) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:
            	    {
            	    if ( (input.LA(1) >= '0' && input.LA(1) <= '9')||(input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
            	        input.consume();
            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;
            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "ID"

    // $ANTLR start "STRING"
    public final void mSTRING() throws RecognitionException {
        try {
            int _type = STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:134:8: ( '\"' (~ ( '\"' | '\\n' | '\\r' ) )* '\"' )
            // src/compilerPackage/MapGrammar.g:134:10: '\"' (~ ( '\"' | '\\n' | '\\r' ) )* '\"'
            {
            match('\"'); 

            // src/compilerPackage/MapGrammar.g:134:14: (~ ( '\"' | '\\n' | '\\r' ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( ((LA3_0 >= '\u0000' && LA3_0 <= '\t')||(LA3_0 >= '\u000B' && LA3_0 <= '\f')||(LA3_0 >= '\u000E' && LA3_0 <= '!')||(LA3_0 >= '#' && LA3_0 <= '\uFFFF')) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:
            	    {
            	    if ( (input.LA(1) >= '\u0000' && input.LA(1) <= '\t')||(input.LA(1) >= '\u000B' && input.LA(1) <= '\f')||(input.LA(1) >= '\u000E' && input.LA(1) <= '!')||(input.LA(1) >= '#' && input.LA(1) <= '\uFFFF') ) {
            	        input.consume();
            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;
            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);


            match('\"'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "STRING"

    // $ANTLR start "COMMENT"
    public final void mCOMMENT() throws RecognitionException {
        try {
            int _type = COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:136:9: ( '//' (~ ( '\\n' | '\\r' ) )* )
            // src/compilerPackage/MapGrammar.g:136:11: '//' (~ ( '\\n' | '\\r' ) )*
            {
            match("//"); 



            // src/compilerPackage/MapGrammar.g:136:16: (~ ( '\\n' | '\\r' ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( ((LA4_0 >= '\u0000' && LA4_0 <= '\t')||(LA4_0 >= '\u000B' && LA4_0 <= '\f')||(LA4_0 >= '\u000E' && LA4_0 <= '\uFFFF')) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:
            	    {
            	    if ( (input.LA(1) >= '\u0000' && input.LA(1) <= '\t')||(input.LA(1) >= '\u000B' && input.LA(1) <= '\f')||(input.LA(1) >= '\u000E' && input.LA(1) <= '\uFFFF') ) {
            	        input.consume();
            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;
            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);


             _channel = HIDDEN; 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "COMMENT"

    // $ANTLR start "WS"
    public final void mWS() throws RecognitionException {
        try {
            int _type = WS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:137:9: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
            // src/compilerPackage/MapGrammar.g:137:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            {
            // src/compilerPackage/MapGrammar.g:137:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            int cnt5=0;
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( ((LA5_0 >= '\t' && LA5_0 <= '\n')||LA5_0=='\r'||LA5_0==' ') ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // src/compilerPackage/MapGrammar.g:
            	    {
            	    if ( (input.LA(1) >= '\t' && input.LA(1) <= '\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
            	        input.consume();
            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;
            	    }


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


             _channel = HIDDEN; 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "WS"

    // $ANTLR start "ERROR"
    public final void mERROR() throws RecognitionException {
        try {
            int _type = ERROR;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MapGrammar.g:140:8: ( . )
            // src/compilerPackage/MapGrammar.g:140:10: .
            {
            matchAny(); 

             if (sh != null) sh.lexicalError(state.tokenStartLine, state.tokenStartCharPositionInLine, getText()); skip(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "ERROR"

    public void mTokens() throws RecognitionException {
        // src/compilerPackage/MapGrammar.g:1:8: ( MAGAZZINO | GRIGLIA | ROBOT | IN | VERSO | BATTERIA | PORTATA | OSTACOLO | MURO | RICARICA | CONSEGNA | PACCO | PESO | DESTINAZIONE | NORD | SUD | EST | OVEST | X | ARROW | LPAREN | RPAREN | COMMA | SC | INT | ID | STRING | COMMENT | WS | ERROR )
        int alt6=30;
        alt6 = dfa6.predict(input);
        switch (alt6) {
            case 1 :
                // src/compilerPackage/MapGrammar.g:1:10: MAGAZZINO
                {
                mMAGAZZINO(); 


                }
                break;
            case 2 :
                // src/compilerPackage/MapGrammar.g:1:20: GRIGLIA
                {
                mGRIGLIA(); 


                }
                break;
            case 3 :
                // src/compilerPackage/MapGrammar.g:1:28: ROBOT
                {
                mROBOT(); 


                }
                break;
            case 4 :
                // src/compilerPackage/MapGrammar.g:1:34: IN
                {
                mIN(); 


                }
                break;
            case 5 :
                // src/compilerPackage/MapGrammar.g:1:37: VERSO
                {
                mVERSO(); 


                }
                break;
            case 6 :
                // src/compilerPackage/MapGrammar.g:1:43: BATTERIA
                {
                mBATTERIA(); 


                }
                break;
            case 7 :
                // src/compilerPackage/MapGrammar.g:1:52: PORTATA
                {
                mPORTATA(); 


                }
                break;
            case 8 :
                // src/compilerPackage/MapGrammar.g:1:60: OSTACOLO
                {
                mOSTACOLO(); 


                }
                break;
            case 9 :
                // src/compilerPackage/MapGrammar.g:1:69: MURO
                {
                mMURO(); 


                }
                break;
            case 10 :
                // src/compilerPackage/MapGrammar.g:1:74: RICARICA
                {
                mRICARICA(); 


                }
                break;
            case 11 :
                // src/compilerPackage/MapGrammar.g:1:83: CONSEGNA
                {
                mCONSEGNA(); 


                }
                break;
            case 12 :
                // src/compilerPackage/MapGrammar.g:1:92: PACCO
                {
                mPACCO(); 


                }
                break;
            case 13 :
                // src/compilerPackage/MapGrammar.g:1:98: PESO
                {
                mPESO(); 


                }
                break;
            case 14 :
                // src/compilerPackage/MapGrammar.g:1:103: DESTINAZIONE
                {
                mDESTINAZIONE(); 


                }
                break;
            case 15 :
                // src/compilerPackage/MapGrammar.g:1:116: NORD
                {
                mNORD(); 


                }
                break;
            case 16 :
                // src/compilerPackage/MapGrammar.g:1:121: SUD
                {
                mSUD(); 


                }
                break;
            case 17 :
                // src/compilerPackage/MapGrammar.g:1:125: EST
                {
                mEST(); 


                }
                break;
            case 18 :
                // src/compilerPackage/MapGrammar.g:1:129: OVEST
                {
                mOVEST(); 


                }
                break;
            case 19 :
                // src/compilerPackage/MapGrammar.g:1:135: X
                {
                mX(); 


                }
                break;
            case 20 :
                // src/compilerPackage/MapGrammar.g:1:137: ARROW
                {
                mARROW(); 


                }
                break;
            case 21 :
                // src/compilerPackage/MapGrammar.g:1:143: LPAREN
                {
                mLPAREN(); 


                }
                break;
            case 22 :
                // src/compilerPackage/MapGrammar.g:1:150: RPAREN
                {
                mRPAREN(); 


                }
                break;
            case 23 :
                // src/compilerPackage/MapGrammar.g:1:157: COMMA
                {
                mCOMMA(); 


                }
                break;
            case 24 :
                // src/compilerPackage/MapGrammar.g:1:163: SC
                {
                mSC(); 


                }
                break;
            case 25 :
                // src/compilerPackage/MapGrammar.g:1:166: INT
                {
                mINT(); 


                }
                break;
            case 26 :
                // src/compilerPackage/MapGrammar.g:1:170: ID
                {
                mID(); 


                }
                break;
            case 27 :
                // src/compilerPackage/MapGrammar.g:1:173: STRING
                {
                mSTRING(); 


                }
                break;
            case 28 :
                // src/compilerPackage/MapGrammar.g:1:180: COMMENT
                {
                mCOMMENT(); 


                }
                break;
            case 29 :
                // src/compilerPackage/MapGrammar.g:1:188: WS
                {
                mWS(); 


                }
                break;
            case 30 :
                // src/compilerPackage/MapGrammar.g:1:191: ERROR
                {
                mERROR(); 


                }
                break;

        }

    }


    protected DFA6 dfa6 = new DFA6(this);
    static final String DFA6_eotS =
        "\1\uffff\15\34\1\55\1\31\6\uffff\2\31\2\uffff\2\34\1\uffff\3\34"+
        "\1\74\14\34\12\uffff\5\34\1\uffff\12\34\1\130\1\131\1\34\1\133\7"+
        "\34\1\143\4\34\1\150\2\uffff\1\34\1\uffff\1\34\1\153\1\34\1\155"+
        "\2\34\1\160\1\uffff\1\34\1\162\2\34\1\uffff\2\34\1\uffff\1\34\1"+
        "\uffff\2\34\1\uffff\1\34\1\uffff\3\34\1\176\2\34\1\u0081\4\34\1"+
        "\uffff\1\u0086\1\u0087\1\uffff\1\u0088\1\u0089\1\34\1\u008b\4\uffff"+
        "\1\34\1\uffff\2\34\1\u008f\1\uffff";
    static final String DFA6_eofS =
        "\u0090\uffff";
    static final String DFA6_minS =
        "\1\0\1\141\1\162\1\151\1\156\1\145\2\141\1\163\1\157\1\145\1\157"+
        "\1\165\1\163\1\60\1\76\6\uffff\1\0\1\57\2\uffff\1\147\1\162\1\uffff"+
        "\1\151\1\142\1\143\1\60\1\162\1\164\1\162\1\143\1\163\1\164\1\145"+
        "\1\156\1\163\1\162\1\144\1\164\12\uffff\1\141\1\157\1\147\1\157"+
        "\1\141\1\uffff\1\163\2\164\1\143\1\157\1\141\2\163\1\164\1\144\2"+
        "\60\1\172\1\60\1\154\1\164\1\162\1\157\1\145\1\141\1\157\1\60\1"+
        "\143\1\164\1\145\1\151\1\60\2\uffff\1\172\1\uffff\1\151\1\60\1\151"+
        "\1\60\1\162\1\164\1\60\1\uffff\1\157\1\60\1\147\1\156\1\uffff\1"+
        "\151\1\141\1\uffff\1\143\1\uffff\1\151\1\141\1\uffff\1\154\1\uffff"+
        "\1\156\1\141\1\156\1\60\2\141\1\60\1\157\1\141\1\172\1\157\1\uffff"+
        "\2\60\1\uffff\2\60\1\151\1\60\4\uffff\1\157\1\uffff\1\156\1\145"+
        "\1\60\1\uffff";
    static final String DFA6_maxS =
        "\1\uffff\1\165\1\162\1\157\1\156\1\145\1\141\1\157\1\166\1\157\1"+
        "\145\1\157\1\165\1\163\1\172\1\76\6\uffff\1\uffff\1\57\2\uffff\1"+
        "\147\1\162\1\uffff\1\151\1\142\1\143\1\172\1\162\1\164\1\162\1\143"+
        "\1\163\1\164\1\145\1\156\1\163\1\162\1\144\1\164\12\uffff\1\141"+
        "\1\157\1\147\1\157\1\141\1\uffff\1\163\2\164\1\143\1\157\1\141\2"+
        "\163\1\164\1\144\4\172\1\154\1\164\1\162\1\157\1\145\1\141\1\157"+
        "\1\172\1\143\1\164\1\145\1\151\1\172\2\uffff\1\172\1\uffff\1\151"+
        "\1\172\1\151\1\172\1\162\1\164\1\172\1\uffff\1\157\1\172\1\147\1"+
        "\156\1\uffff\1\151\1\141\1\uffff\1\143\1\uffff\1\151\1\141\1\uffff"+
        "\1\154\1\uffff\1\156\1\141\1\156\1\172\2\141\1\172\1\157\1\141\1"+
        "\172\1\157\1\uffff\2\172\1\uffff\2\172\1\151\1\172\4\uffff\1\157"+
        "\1\uffff\1\156\1\145\1\172\1\uffff";
    static final String DFA6_acceptS =
        "\20\uffff\1\25\1\26\1\27\1\30\1\31\1\32\2\uffff\1\35\1\36\2\uffff"+
        "\1\32\20\uffff\1\23\1\24\1\25\1\26\1\27\1\30\1\31\1\33\1\34\1\35"+
        "\5\uffff\1\4\33\uffff\1\20\1\21\1\uffff\1\11\7\uffff\1\15\4\uffff"+
        "\1\17\2\uffff\1\3\1\uffff\1\5\2\uffff\1\14\1\uffff\1\22\13\uffff"+
        "\1\2\2\uffff\1\7\4\uffff\1\12\1\6\1\10\1\13\1\uffff\1\1\3\uffff"+
        "\1\16";
    static final String DFA6_specialS =
        "\1\1\25\uffff\1\0\171\uffff}>";
    static final String[] DFA6_transitionS = {
            "\11\31\2\30\2\31\1\30\22\31\1\30\1\31\1\26\5\31\1\20\1\21\2"+
            "\31\1\22\1\17\1\31\1\27\12\24\1\31\1\23\5\31\32\25\4\31\1\25"+
            "\1\31\1\25\1\6\1\11\1\12\1\15\1\25\1\2\1\25\1\4\3\25\1\1\1\13"+
            "\1\10\1\7\1\25\1\3\1\14\2\25\1\5\1\25\1\16\2\25\uff85\31",
            "\1\32\23\uffff\1\33",
            "\1\35",
            "\1\37\5\uffff\1\36",
            "\1\40",
            "\1\41",
            "\1\42",
            "\1\44\3\uffff\1\45\11\uffff\1\43",
            "\1\46\2\uffff\1\47",
            "\1\50",
            "\1\51",
            "\1\52",
            "\1\53",
            "\1\54",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\56",
            "",
            "",
            "",
            "",
            "",
            "",
            "\12\64\1\uffff\2\64\1\uffff\ufff2\64",
            "\1\65",
            "",
            "",
            "\1\67",
            "\1\70",
            "",
            "\1\71",
            "\1\72",
            "\1\73",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\75",
            "\1\76",
            "\1\77",
            "\1\100",
            "\1\101",
            "\1\102",
            "\1\103",
            "\1\104",
            "\1\105",
            "\1\106",
            "\1\107",
            "\1\110",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\111",
            "\1\112",
            "\1\113",
            "\1\114",
            "\1\115",
            "",
            "\1\116",
            "\1\117",
            "\1\120",
            "\1\121",
            "\1\122",
            "\1\123",
            "\1\124",
            "\1\125",
            "\1\126",
            "\1\127",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\132",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\134",
            "\1\135",
            "\1\136",
            "\1\137",
            "\1\140",
            "\1\141",
            "\1\142",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\144",
            "\1\145",
            "\1\146",
            "\1\147",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "",
            "\1\151",
            "",
            "\1\152",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\154",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\156",
            "\1\157",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\1\161",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\163",
            "\1\164",
            "",
            "\1\165",
            "\1\166",
            "",
            "\1\167",
            "",
            "\1\170",
            "\1\171",
            "",
            "\1\172",
            "",
            "\1\173",
            "\1\174",
            "\1\175",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\177",
            "\1\u0080",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u0082",
            "\1\u0083",
            "\1\u0084",
            "\1\u0085",
            "",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "\1\u008a",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            "",
            "",
            "",
            "",
            "\1\u008c",
            "",
            "\1\u008d",
            "\1\u008e",
            "\12\34\7\uffff\32\34\4\uffff\1\34\1\uffff\32\34",
            ""
    };

    static final short[] DFA6_eot = DFA.unpackEncodedString(DFA6_eotS);
    static final short[] DFA6_eof = DFA.unpackEncodedString(DFA6_eofS);
    static final char[] DFA6_min = DFA.unpackEncodedStringToUnsignedChars(DFA6_minS);
    static final char[] DFA6_max = DFA.unpackEncodedStringToUnsignedChars(DFA6_maxS);
    static final short[] DFA6_accept = DFA.unpackEncodedString(DFA6_acceptS);
    static final short[] DFA6_special = DFA.unpackEncodedString(DFA6_specialS);
    static final short[][] DFA6_transition;

    static {
        int numStates = DFA6_transitionS.length;
        DFA6_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA6_transition[i] = DFA.unpackEncodedString(DFA6_transitionS[i]);
        }
    }

    class DFA6 extends DFA {

        public DFA6(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 6;
            this.eot = DFA6_eot;
            this.eof = DFA6_eof;
            this.min = DFA6_min;
            this.max = DFA6_max;
            this.accept = DFA6_accept;
            this.special = DFA6_special;
            this.transition = DFA6_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( MAGAZZINO | GRIGLIA | ROBOT | IN | VERSO | BATTERIA | PORTATA | OSTACOLO | MURO | RICARICA | CONSEGNA | PACCO | PESO | DESTINAZIONE | NORD | SUD | EST | OVEST | X | ARROW | LPAREN | RPAREN | COMMA | SC | INT | ID | STRING | COMMENT | WS | ERROR );";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            IntStream input = _input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA6_22 = input.LA(1);

                        s = -1;
                        if ( ((LA6_22 >= '\u0000' && LA6_22 <= '\t')||(LA6_22 >= '\u000B' && LA6_22 <= '\f')||(LA6_22 >= '\u000E' && LA6_22 <= '\uFFFF')) ) {s = 52;}

                        else s = 25;

                        if ( s>=0 ) return s;
                        break;

                    case 1 : 
                        int LA6_0 = input.LA(1);

                        s = -1;
                        if ( (LA6_0=='m') ) {s = 1;}

                        else if ( (LA6_0=='g') ) {s = 2;}

                        else if ( (LA6_0=='r') ) {s = 3;}

                        else if ( (LA6_0=='i') ) {s = 4;}

                        else if ( (LA6_0=='v') ) {s = 5;}

                        else if ( (LA6_0=='b') ) {s = 6;}

                        else if ( (LA6_0=='p') ) {s = 7;}

                        else if ( (LA6_0=='o') ) {s = 8;}

                        else if ( (LA6_0=='c') ) {s = 9;}

                        else if ( (LA6_0=='d') ) {s = 10;}

                        else if ( (LA6_0=='n') ) {s = 11;}

                        else if ( (LA6_0=='s') ) {s = 12;}

                        else if ( (LA6_0=='e') ) {s = 13;}

                        else if ( (LA6_0=='x') ) {s = 14;}

                        else if ( (LA6_0=='-') ) {s = 15;}

                        else if ( (LA6_0=='(') ) {s = 16;}

                        else if ( (LA6_0==')') ) {s = 17;}

                        else if ( (LA6_0==',') ) {s = 18;}

                        else if ( (LA6_0==';') ) {s = 19;}

                        else if ( ((LA6_0 >= '0' && LA6_0 <= '9')) ) {s = 20;}

                        else if ( ((LA6_0 >= 'A' && LA6_0 <= 'Z')||LA6_0=='_'||LA6_0=='a'||LA6_0=='f'||LA6_0=='h'||(LA6_0 >= 'j' && LA6_0 <= 'l')||LA6_0=='q'||(LA6_0 >= 't' && LA6_0 <= 'u')||LA6_0=='w'||(LA6_0 >= 'y' && LA6_0 <= 'z')) ) {s = 21;}

                        else if ( (LA6_0=='\"') ) {s = 22;}

                        else if ( (LA6_0=='/') ) {s = 23;}

                        else if ( ((LA6_0 >= '\t' && LA6_0 <= '\n')||LA6_0=='\r'||LA6_0==' ') ) {s = 24;}

                        else if ( ((LA6_0 >= '\u0000' && LA6_0 <= '\b')||(LA6_0 >= '\u000B' && LA6_0 <= '\f')||(LA6_0 >= '\u000E' && LA6_0 <= '\u001F')||LA6_0=='!'||(LA6_0 >= '#' && LA6_0 <= '\'')||(LA6_0 >= '*' && LA6_0 <= '+')||LA6_0=='.'||LA6_0==':'||(LA6_0 >= '<' && LA6_0 <= '@')||(LA6_0 >= '[' && LA6_0 <= '^')||LA6_0=='`'||(LA6_0 >= '{' && LA6_0 <= '\uFFFF')) ) {s = 25;}

                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 6, _s, input);
            error(nvae);
            throw nvae;
        }

    }
 

}