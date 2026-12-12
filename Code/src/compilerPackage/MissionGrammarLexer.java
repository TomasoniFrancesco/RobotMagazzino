// $ANTLR 3.4 src/compilerPackage/MissionGrammar.g 2026-12-10 10:03:01

package compilerPackage;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked"})
public class MissionGrammarLexer extends Lexer {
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

      public SemanticHandler sh;

      public MissionGrammarLexer(CharStream input, SemanticHandler sh) {
        this(input);
        this.sh = sh;
      }


    // delegates
    // delegators
    public Lexer[] getDelegates() {
        return new Lexer[] {};
    }

    public MissionGrammarLexer() {} 
    public MissionGrammarLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public MissionGrammarLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);
    }
    public String getGrammarFileName() { return "src/compilerPackage/MissionGrammar.g"; }

    // $ANTLR start "MISSIONE"
    public final void mMISSIONE() throws RecognitionException {
        try {
            int _type = MISSIONE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:151:12: ( 'missione' )
            // src/compilerPackage/MissionGrammar.g:151:14: 'missione'
            {
            match("missione"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "MISSIONE"

    // $ANTLR start "AVANZA"
    public final void mAVANZA() throws RecognitionException {
        try {
            int _type = AVANZA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:152:12: ( 'avanza' )
            // src/compilerPackage/MissionGrammar.g:152:14: 'avanza'
            {
            match("avanza"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "AVANZA"

    // $ANTLR start "RUOTA"
    public final void mRUOTA() throws RecognitionException {
        try {
            int _type = RUOTA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:153:12: ( 'ruota' )
            // src/compilerPackage/MissionGrammar.g:153:14: 'ruota'
            {
            match("ruota"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RUOTA"

    // $ANTLR start "DESTRA"
    public final void mDESTRA() throws RecognitionException {
        try {
            int _type = DESTRA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:154:12: ( 'destra' )
            // src/compilerPackage/MissionGrammar.g:154:14: 'destra'
            {
            match("destra"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "DESTRA"

    // $ANTLR start "SINISTRA"
    public final void mSINISTRA() throws RecognitionException {
        try {
            int _type = SINISTRA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:155:12: ( 'sinistra' )
            // src/compilerPackage/MissionGrammar.g:155:14: 'sinistra'
            {
            match("sinistra"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "SINISTRA"

    // $ANTLR start "RACCOGLI"
    public final void mRACCOGLI() throws RecognitionException {
        try {
            int _type = RACCOGLI;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:156:12: ( 'raccogli' )
            // src/compilerPackage/MissionGrammar.g:156:14: 'raccogli'
            {
            match("raccogli"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RACCOGLI"

    // $ANTLR start "DEPOSITA"
    public final void mDEPOSITA() throws RecognitionException {
        try {
            int _type = DEPOSITA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:157:12: ( 'deposita' )
            // src/compilerPackage/MissionGrammar.g:157:14: 'deposita'
            {
            match("deposita"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "DEPOSITA"

    // $ANTLR start "RICARICA"
    public final void mRICARICA() throws RecognitionException {
        try {
            int _type = RICARICA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:158:12: ( 'ricarica' )
            // src/compilerPackage/MissionGrammar.g:158:14: 'ricarica'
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

    // $ANTLR start "FERMA"
    public final void mFERMA() throws RecognitionException {
        try {
            int _type = FERMA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:159:12: ( 'ferma' )
            // src/compilerPackage/MissionGrammar.g:159:14: 'ferma'
            {
            match("ferma"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "FERMA"

    // $ANTLR start "RIPETI"
    public final void mRIPETI() throws RecognitionException {
        try {
            int _type = RIPETI;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:160:12: ( 'ripeti' )
            // src/compilerPackage/MissionGrammar.g:160:14: 'ripeti'
            {
            match("ripeti"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RIPETI"

    // $ANTLR start "MENTRE"
    public final void mMENTRE() throws RecognitionException {
        try {
            int _type = MENTRE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:161:12: ( 'mentre' )
            // src/compilerPackage/MissionGrammar.g:161:14: 'mentre'
            {
            match("mentre"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "MENTRE"

    // $ANTLR start "SE"
    public final void mSE() throws RecognitionException {
        try {
            int _type = SE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:162:12: ( 'se' )
            // src/compilerPackage/MissionGrammar.g:162:14: 'se'
            {
            match("se"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "SE"

    // $ANTLR start "ALTRIMENTI"
    public final void mALTRIMENTI() throws RecognitionException {
        try {
            int _type = ALTRIMENTI;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:163:12: ( 'altrimenti' )
            // src/compilerPackage/MissionGrammar.g:163:14: 'altrimenti'
            {
            match("altrimenti"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "ALTRIMENTI"

    // $ANTLR start "OSTACOLO"
    public final void mOSTACOLO() throws RecognitionException {
        try {
            int _type = OSTACOLO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:165:12: ( 'ostacolo' )
            // src/compilerPackage/MissionGrammar.g:165:14: 'ostacolo'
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

    // $ANTLR start "LIBERO"
    public final void mLIBERO() throws RecognitionException {
        try {
            int _type = LIBERO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:166:12: ( 'libero' )
            // src/compilerPackage/MissionGrammar.g:166:14: 'libero'
            {
            match("libero"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "LIBERO"

    // $ANTLR start "SU"
    public final void mSU() throws RecognitionException {
        try {
            int _type = SU;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:167:12: ( 'su' )
            // src/compilerPackage/MissionGrammar.g:167:14: 'su'
            {
            match("su"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "SU"

    // $ANTLR start "PACCO"
    public final void mPACCO() throws RecognitionException {
        try {
            int _type = PACCO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:168:12: ( 'pacco' )
            // src/compilerPackage/MissionGrammar.g:168:14: 'pacco'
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

    // $ANTLR start "CONSEGNA"
    public final void mCONSEGNA() throws RecognitionException {
        try {
            int _type = CONSEGNA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:169:12: ( 'consegna' )
            // src/compilerPackage/MissionGrammar.g:169:14: 'consegna'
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

    // $ANTLR start "TRASPORTA"
    public final void mTRASPORTA() throws RecognitionException {
        try {
            int _type = TRASPORTA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:170:12: ( 'trasporta' )
            // src/compilerPackage/MissionGrammar.g:170:14: 'trasporta'
            {
            match("trasporta"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "TRASPORTA"

    // $ANTLR start "RIVOLTO"
    public final void mRIVOLTO() throws RecognitionException {
        try {
            int _type = RIVOLTO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:171:12: ( 'rivolto' )
            // src/compilerPackage/MissionGrammar.g:171:14: 'rivolto'
            {
            match("rivolto"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RIVOLTO"

    // $ANTLR start "NORD"
    public final void mNORD() throws RecognitionException {
        try {
            int _type = NORD;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:172:12: ( 'nord' )
            // src/compilerPackage/MissionGrammar.g:172:14: 'nord'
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
            // src/compilerPackage/MissionGrammar.g:173:12: ( 'sud' )
            // src/compilerPackage/MissionGrammar.g:173:14: 'sud'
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
            // src/compilerPackage/MissionGrammar.g:174:12: ( 'est' )
            // src/compilerPackage/MissionGrammar.g:174:14: 'est'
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
            // src/compilerPackage/MissionGrammar.g:175:12: ( 'ovest' )
            // src/compilerPackage/MissionGrammar.g:175:14: 'ovest'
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

    // $ANTLR start "BATTERIA"
    public final void mBATTERIA() throws RecognitionException {
        try {
            int _type = BATTERIA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:177:12: ( 'batteria' )
            // src/compilerPackage/MissionGrammar.g:177:14: 'batteria'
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

    // $ANTLR start "CARICO"
    public final void mCARICO() throws RecognitionException {
        try {
            int _type = CARICO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:178:12: ( 'carico' )
            // src/compilerPackage/MissionGrammar.g:178:14: 'carico'
            {
            match("carico"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "CARICO"

    // $ANTLR start "PORTATA"
    public final void mPORTATA() throws RecognitionException {
        try {
            int _type = PORTATA;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:179:12: ( 'portata' )
            // src/compilerPackage/MissionGrammar.g:179:14: 'portata'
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

    // $ANTLR start "PESO"
    public final void mPESO() throws RecognitionException {
        try {
            int _type = PESO;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:180:12: ( 'peso' )
            // src/compilerPackage/MissionGrammar.g:180:14: 'peso'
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

    // $ANTLR start "RIMASTI"
    public final void mRIMASTI() throws RecognitionException {
        try {
            int _type = RIMASTI;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:181:12: ( 'rimasti' )
            // src/compilerPackage/MissionGrammar.g:181:14: 'rimasti'
            {
            match("rimasti"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RIMASTI"

    // $ANTLR start "NON"
    public final void mNON() throws RecognitionException {
        try {
            int _type = NON;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:183:12: ( 'non' )
            // src/compilerPackage/MissionGrammar.g:183:14: 'non'
            {
            match("non"); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "NON"

    // $ANTLR start "E"
    public final void mE() throws RecognitionException {
        try {
            int _type = E;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:184:12: ( 'e' )
            // src/compilerPackage/MissionGrammar.g:184:14: 'e'
            {
            match('e'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "E"

    // $ANTLR start "O"
    public final void mO() throws RecognitionException {
        try {
            int _type = O;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:185:12: ( 'o' )
            // src/compilerPackage/MissionGrammar.g:185:14: 'o'
            {
            match('o'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "O"

    // $ANTLR start "LE"
    public final void mLE() throws RecognitionException {
        try {
            int _type = LE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:187:8: ( '<=' )
            // src/compilerPackage/MissionGrammar.g:187:10: '<='
            {
            match("<="); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "LE"

    // $ANTLR start "GE"
    public final void mGE() throws RecognitionException {
        try {
            int _type = GE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:188:8: ( '>=' )
            // src/compilerPackage/MissionGrammar.g:188:10: '>='
            {
            match(">="); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "GE"

    // $ANTLR start "LT"
    public final void mLT() throws RecognitionException {
        try {
            int _type = LT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:189:8: ( '<' )
            // src/compilerPackage/MissionGrammar.g:189:10: '<'
            {
            match('<'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "LT"

    // $ANTLR start "GT"
    public final void mGT() throws RecognitionException {
        try {
            int _type = GT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:190:8: ( '>' )
            // src/compilerPackage/MissionGrammar.g:190:10: '>'
            {
            match('>'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "GT"

    // $ANTLR start "EQ"
    public final void mEQ() throws RecognitionException {
        try {
            int _type = EQ;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:191:8: ( '==' )
            // src/compilerPackage/MissionGrammar.g:191:10: '=='
            {
            match("=="); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "EQ"

    // $ANTLR start "NE"
    public final void mNE() throws RecognitionException {
        try {
            int _type = NE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:192:8: ( '!=' )
            // src/compilerPackage/MissionGrammar.g:192:10: '!='
            {
            match("!="); 



            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "NE"

    // $ANTLR start "PLUS"
    public final void mPLUS() throws RecognitionException {
        try {
            int _type = PLUS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:193:8: ( '+' )
            // src/compilerPackage/MissionGrammar.g:193:10: '+'
            {
            match('+'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "PLUS"

    // $ANTLR start "MINUS"
    public final void mMINUS() throws RecognitionException {
        try {
            int _type = MINUS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:194:8: ( '-' )
            // src/compilerPackage/MissionGrammar.g:194:10: '-'
            {
            match('-'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "MINUS"

    // $ANTLR start "LBRACE"
    public final void mLBRACE() throws RecognitionException {
        try {
            int _type = LBRACE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:195:8: ( '{' )
            // src/compilerPackage/MissionGrammar.g:195:10: '{'
            {
            match('{'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "LBRACE"

    // $ANTLR start "RBRACE"
    public final void mRBRACE() throws RecognitionException {
        try {
            int _type = RBRACE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:196:8: ( '}' )
            // src/compilerPackage/MissionGrammar.g:196:10: '}'
            {
            match('}'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        	// do for sure before leaving
        }
    }
    // $ANTLR end "RBRACE"

    // $ANTLR start "LPAREN"
    public final void mLPAREN() throws RecognitionException {
        try {
            int _type = LPAREN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:197:8: ( '(' )
            // src/compilerPackage/MissionGrammar.g:197:10: '('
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
            // src/compilerPackage/MissionGrammar.g:198:8: ( ')' )
            // src/compilerPackage/MissionGrammar.g:198:10: ')'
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

    // $ANTLR start "SC"
    public final void mSC() throws RecognitionException {
        try {
            int _type = SC;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:199:8: ( ';' )
            // src/compilerPackage/MissionGrammar.g:199:10: ';'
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
            // src/compilerPackage/MissionGrammar.g:201:8: ( ( '0' .. '9' )+ )
            // src/compilerPackage/MissionGrammar.g:201:10: ( '0' .. '9' )+
            {
            // src/compilerPackage/MissionGrammar.g:201:10: ( '0' .. '9' )+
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
            	    // src/compilerPackage/MissionGrammar.g:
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
            // src/compilerPackage/MissionGrammar.g:202:8: ( ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )* )
            // src/compilerPackage/MissionGrammar.g:202:10: ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            {
            if ( (input.LA(1) >= 'A' && input.LA(1) <= 'Z')||input.LA(1)=='_'||(input.LA(1) >= 'a' && input.LA(1) <= 'z') ) {
                input.consume();
            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;
            }


            // src/compilerPackage/MissionGrammar.g:202:38: ( 'a' .. 'z' | 'A' .. 'Z' | '0' .. '9' | '_' )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0 >= '0' && LA2_0 <= '9')||(LA2_0 >= 'A' && LA2_0 <= 'Z')||LA2_0=='_'||(LA2_0 >= 'a' && LA2_0 <= 'z')) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:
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

    // $ANTLR start "COMMENT"
    public final void mCOMMENT() throws RecognitionException {
        try {
            int _type = COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // src/compilerPackage/MissionGrammar.g:204:9: ( '//' (~ ( '\\n' | '\\r' ) )* )
            // src/compilerPackage/MissionGrammar.g:204:11: '//' (~ ( '\\n' | '\\r' ) )*
            {
            match("//"); 



            // src/compilerPackage/MissionGrammar.g:204:16: (~ ( '\\n' | '\\r' ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( ((LA3_0 >= '\u0000' && LA3_0 <= '\t')||(LA3_0 >= '\u000B' && LA3_0 <= '\f')||(LA3_0 >= '\u000E' && LA3_0 <= '\uFFFF')) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:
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
            	    break loop3;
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
            // src/compilerPackage/MissionGrammar.g:205:9: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
            // src/compilerPackage/MissionGrammar.g:205:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            {
            // src/compilerPackage/MissionGrammar.g:205:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            int cnt4=0;
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( ((LA4_0 >= '\t' && LA4_0 <= '\n')||LA4_0=='\r'||LA4_0==' ') ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // src/compilerPackage/MissionGrammar.g:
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
            	    if ( cnt4 >= 1 ) break loop4;
                        EarlyExitException eee =
                            new EarlyExitException(4, input);
                        throw eee;
                }
                cnt4++;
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
            // src/compilerPackage/MissionGrammar.g:207:8: ( . )
            // src/compilerPackage/MissionGrammar.g:207:10: .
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
        // src/compilerPackage/MissionGrammar.g:1:8: ( MISSIONE | AVANZA | RUOTA | DESTRA | SINISTRA | RACCOGLI | DEPOSITA | RICARICA | FERMA | RIPETI | MENTRE | SE | ALTRIMENTI | OSTACOLO | LIBERO | SU | PACCO | CONSEGNA | TRASPORTA | RIVOLTO | NORD | SUD | EST | OVEST | BATTERIA | CARICO | PORTATA | PESO | RIMASTI | NON | E | O | LE | GE | LT | GT | EQ | NE | PLUS | MINUS | LBRACE | RBRACE | LPAREN | RPAREN | SC | INT | ID | COMMENT | WS | ERROR )
        int alt5=50;
        alt5 = dfa5.predict(input);
        switch (alt5) {
            case 1 :
                // src/compilerPackage/MissionGrammar.g:1:10: MISSIONE
                {
                mMISSIONE(); 


                }
                break;
            case 2 :
                // src/compilerPackage/MissionGrammar.g:1:19: AVANZA
                {
                mAVANZA(); 


                }
                break;
            case 3 :
                // src/compilerPackage/MissionGrammar.g:1:26: RUOTA
                {
                mRUOTA(); 


                }
                break;
            case 4 :
                // src/compilerPackage/MissionGrammar.g:1:32: DESTRA
                {
                mDESTRA(); 


                }
                break;
            case 5 :
                // src/compilerPackage/MissionGrammar.g:1:39: SINISTRA
                {
                mSINISTRA(); 


                }
                break;
            case 6 :
                // src/compilerPackage/MissionGrammar.g:1:48: RACCOGLI
                {
                mRACCOGLI(); 


                }
                break;
            case 7 :
                // src/compilerPackage/MissionGrammar.g:1:57: DEPOSITA
                {
                mDEPOSITA(); 


                }
                break;
            case 8 :
                // src/compilerPackage/MissionGrammar.g:1:66: RICARICA
                {
                mRICARICA(); 


                }
                break;
            case 9 :
                // src/compilerPackage/MissionGrammar.g:1:75: FERMA
                {
                mFERMA(); 


                }
                break;
            case 10 :
                // src/compilerPackage/MissionGrammar.g:1:81: RIPETI
                {
                mRIPETI(); 


                }
                break;
            case 11 :
                // src/compilerPackage/MissionGrammar.g:1:88: MENTRE
                {
                mMENTRE(); 


                }
                break;
            case 12 :
                // src/compilerPackage/MissionGrammar.g:1:95: SE
                {
                mSE(); 


                }
                break;
            case 13 :
                // src/compilerPackage/MissionGrammar.g:1:98: ALTRIMENTI
                {
                mALTRIMENTI(); 


                }
                break;
            case 14 :
                // src/compilerPackage/MissionGrammar.g:1:109: OSTACOLO
                {
                mOSTACOLO(); 


                }
                break;
            case 15 :
                // src/compilerPackage/MissionGrammar.g:1:118: LIBERO
                {
                mLIBERO(); 


                }
                break;
            case 16 :
                // src/compilerPackage/MissionGrammar.g:1:125: SU
                {
                mSU(); 


                }
                break;
            case 17 :
                // src/compilerPackage/MissionGrammar.g:1:128: PACCO
                {
                mPACCO(); 


                }
                break;
            case 18 :
                // src/compilerPackage/MissionGrammar.g:1:134: CONSEGNA
                {
                mCONSEGNA(); 


                }
                break;
            case 19 :
                // src/compilerPackage/MissionGrammar.g:1:143: TRASPORTA
                {
                mTRASPORTA(); 


                }
                break;
            case 20 :
                // src/compilerPackage/MissionGrammar.g:1:153: RIVOLTO
                {
                mRIVOLTO(); 


                }
                break;
            case 21 :
                // src/compilerPackage/MissionGrammar.g:1:161: NORD
                {
                mNORD(); 


                }
                break;
            case 22 :
                // src/compilerPackage/MissionGrammar.g:1:166: SUD
                {
                mSUD(); 


                }
                break;
            case 23 :
                // src/compilerPackage/MissionGrammar.g:1:170: EST
                {
                mEST(); 


                }
                break;
            case 24 :
                // src/compilerPackage/MissionGrammar.g:1:174: OVEST
                {
                mOVEST(); 


                }
                break;
            case 25 :
                // src/compilerPackage/MissionGrammar.g:1:180: BATTERIA
                {
                mBATTERIA(); 


                }
                break;
            case 26 :
                // src/compilerPackage/MissionGrammar.g:1:189: CARICO
                {
                mCARICO(); 


                }
                break;
            case 27 :
                // src/compilerPackage/MissionGrammar.g:1:196: PORTATA
                {
                mPORTATA(); 


                }
                break;
            case 28 :
                // src/compilerPackage/MissionGrammar.g:1:204: PESO
                {
                mPESO(); 


                }
                break;
            case 29 :
                // src/compilerPackage/MissionGrammar.g:1:209: RIMASTI
                {
                mRIMASTI(); 


                }
                break;
            case 30 :
                // src/compilerPackage/MissionGrammar.g:1:217: NON
                {
                mNON(); 


                }
                break;
            case 31 :
                // src/compilerPackage/MissionGrammar.g:1:221: E
                {
                mE(); 


                }
                break;
            case 32 :
                // src/compilerPackage/MissionGrammar.g:1:223: O
                {
                mO(); 


                }
                break;
            case 33 :
                // src/compilerPackage/MissionGrammar.g:1:225: LE
                {
                mLE(); 


                }
                break;
            case 34 :
                // src/compilerPackage/MissionGrammar.g:1:228: GE
                {
                mGE(); 


                }
                break;
            case 35 :
                // src/compilerPackage/MissionGrammar.g:1:231: LT
                {
                mLT(); 


                }
                break;
            case 36 :
                // src/compilerPackage/MissionGrammar.g:1:234: GT
                {
                mGT(); 


                }
                break;
            case 37 :
                // src/compilerPackage/MissionGrammar.g:1:237: EQ
                {
                mEQ(); 


                }
                break;
            case 38 :
                // src/compilerPackage/MissionGrammar.g:1:240: NE
                {
                mNE(); 


                }
                break;
            case 39 :
                // src/compilerPackage/MissionGrammar.g:1:243: PLUS
                {
                mPLUS(); 


                }
                break;
            case 40 :
                // src/compilerPackage/MissionGrammar.g:1:248: MINUS
                {
                mMINUS(); 


                }
                break;
            case 41 :
                // src/compilerPackage/MissionGrammar.g:1:254: LBRACE
                {
                mLBRACE(); 


                }
                break;
            case 42 :
                // src/compilerPackage/MissionGrammar.g:1:261: RBRACE
                {
                mRBRACE(); 


                }
                break;
            case 43 :
                // src/compilerPackage/MissionGrammar.g:1:268: LPAREN
                {
                mLPAREN(); 


                }
                break;
            case 44 :
                // src/compilerPackage/MissionGrammar.g:1:275: RPAREN
                {
                mRPAREN(); 


                }
                break;
            case 45 :
                // src/compilerPackage/MissionGrammar.g:1:282: SC
                {
                mSC(); 


                }
                break;
            case 46 :
                // src/compilerPackage/MissionGrammar.g:1:285: INT
                {
                mINT(); 


                }
                break;
            case 47 :
                // src/compilerPackage/MissionGrammar.g:1:289: ID
                {
                mID(); 


                }
                break;
            case 48 :
                // src/compilerPackage/MissionGrammar.g:1:292: COMMENT
                {
                mCOMMENT(); 


                }
                break;
            case 49 :
                // src/compilerPackage/MissionGrammar.g:1:300: WS
                {
                mWS(); 


                }
                break;
            case 50 :
                // src/compilerPackage/MissionGrammar.g:1:303: ERROR
                {
                mERROR(); 


                }
                break;

        }

    }


    protected DFA5 dfa5 = new DFA5(this);
    static final String DFA5_eotS =
        "\1\uffff\6\41\1\56\5\41\1\70\1\41\1\73\1\75\2\36\11\uffff\1\36\2"+
        "\uffff\2\41\1\uffff\7\41\1\127\1\131\3\41\1\uffff\11\41\1\uffff"+
        "\1\41\20\uffff\15\41\1\uffff\1\165\1\uffff\13\41\1\u0081\1\u0082"+
        "\16\41\1\uffff\6\41\1\u0097\3\41\1\u009b\2\uffff\5\41\1\u00a1\10"+
        "\41\1\u00aa\1\41\1\u00ac\1\41\1\u00ae\1\41\1\uffff\3\41\1\uffff"+
        "\2\41\1\u00b5\1\u00b6\1\41\1\uffff\2\41\1\u00ba\2\41\1\u00bd\2\41"+
        "\1\uffff\1\41\1\uffff\1\u00c1\1\uffff\2\41\1\u00c4\3\41\2\uffff"+
        "\3\41\1\uffff\1\u00cb\1\u00cc\1\uffff\3\41\1\uffff\1\u00d0\1\41"+
        "\1\uffff\2\41\1\u00d4\1\41\1\u00d6\1\u00d7\2\uffff\1\u00d8\1\u00d9"+
        "\1\u00da\1\uffff\1\u00db\1\41\1\u00dd\1\uffff\1\41\6\uffff\1\u00df"+
        "\1\uffff\1\u00e0\2\uffff";
    static final String DFA5_eofS =
        "\u00e1\uffff";
    static final String DFA5_minS =
        "\1\0\1\145\1\154\1\141\3\145\1\60\1\151\2\141\1\162\1\157\1\60\1"+
        "\141\4\75\11\uffff\1\57\2\uffff\1\163\1\156\1\uffff\1\141\1\164"+
        "\1\157\2\143\1\160\1\156\2\60\1\162\1\164\1\145\1\uffff\1\142\1"+
        "\143\1\162\1\163\1\156\1\162\1\141\1\156\1\164\1\uffff\1\164\20"+
        "\uffff\1\163\1\164\1\156\1\162\1\164\1\143\1\141\1\145\1\157\1\141"+
        "\1\164\1\157\1\151\1\uffff\1\60\1\uffff\1\155\1\141\1\163\1\145"+
        "\1\143\1\164\1\157\1\163\1\151\1\163\1\144\2\60\1\164\1\151\1\162"+
        "\1\172\1\151\1\141\1\157\1\162\1\164\1\154\1\163\1\162\2\163\1\uffff"+
        "\1\141\1\143\1\164\1\162\1\157\1\141\1\60\1\145\1\143\1\160\1\60"+
        "\2\uffff\1\145\1\157\1\145\1\141\1\155\1\60\1\147\2\151\2\164\1"+
        "\141\1\151\1\164\1\60\1\157\1\60\1\157\1\60\1\164\1\uffff\1\147"+
        "\2\157\1\uffff\1\162\1\156\2\60\1\145\1\uffff\1\154\1\143\1\60\1"+
        "\157\1\151\1\60\1\164\1\162\1\uffff\1\154\1\uffff\1\60\1\uffff\1"+
        "\141\1\156\1\60\1\162\1\151\1\145\2\uffff\1\156\1\151\1\141\1\uffff"+
        "\2\60\1\uffff\2\141\1\157\1\uffff\1\60\1\141\1\uffff\1\164\1\141"+
        "\1\60\1\164\2\60\2\uffff\3\60\1\uffff\1\60\1\141\1\60\1\uffff\1"+
        "\151\6\uffff\1\60\1\uffff\1\60\2\uffff";
    static final String DFA5_maxS =
        "\1\uffff\1\151\1\166\1\165\1\145\1\165\1\145\1\172\1\151\2\157\1"+
        "\162\1\157\1\172\1\141\4\75\11\uffff\1\57\2\uffff\1\163\1\156\1"+
        "\uffff\1\141\1\164\1\157\1\143\1\166\1\163\1\156\2\172\1\162\1\164"+
        "\1\145\1\uffff\1\142\1\143\1\162\1\163\1\156\1\162\1\141\1\162\1"+
        "\164\1\uffff\1\164\20\uffff\1\163\1\164\1\156\1\162\1\164\1\143"+
        "\1\141\1\145\1\157\1\141\1\164\1\157\1\151\1\uffff\1\172\1\uffff"+
        "\1\155\1\141\1\163\1\145\1\143\1\164\1\157\1\163\1\151\1\163\1\144"+
        "\2\172\1\164\1\151\1\162\1\172\1\151\1\141\1\157\1\162\1\164\1\154"+
        "\1\163\1\162\2\163\1\uffff\1\141\1\143\1\164\1\162\1\157\1\141\1"+
        "\172\1\145\1\143\1\160\1\172\2\uffff\1\145\1\157\1\145\1\141\1\155"+
        "\1\172\1\147\2\151\2\164\1\141\1\151\1\164\1\172\1\157\1\172\1\157"+
        "\1\172\1\164\1\uffff\1\147\2\157\1\uffff\1\162\1\156\2\172\1\145"+
        "\1\uffff\1\154\1\143\1\172\1\157\1\151\1\172\1\164\1\162\1\uffff"+
        "\1\154\1\uffff\1\172\1\uffff\1\141\1\156\1\172\1\162\1\151\1\145"+
        "\2\uffff\1\156\1\151\1\141\1\uffff\2\172\1\uffff\2\141\1\157\1\uffff"+
        "\1\172\1\141\1\uffff\1\164\1\141\1\172\1\164\2\172\2\uffff\3\172"+
        "\1\uffff\1\172\1\141\1\172\1\uffff\1\151\6\uffff\1\172\1\uffff\1"+
        "\172\2\uffff";
    static final String DFA5_acceptS =
        "\23\uffff\1\47\1\50\1\51\1\52\1\53\1\54\1\55\1\56\1\57\1\uffff\1"+
        "\61\1\62\2\uffff\1\57\14\uffff\1\40\11\uffff\1\37\1\uffff\1\41\1"+
        "\43\1\42\1\44\1\45\1\46\1\47\1\50\1\51\1\52\1\53\1\54\1\55\1\56"+
        "\1\60\1\61\15\uffff\1\14\1\uffff\1\20\33\uffff\1\26\13\uffff\1\36"+
        "\1\27\24\uffff\1\34\3\uffff\1\25\5\uffff\1\3\10\uffff\1\11\1\uffff"+
        "\1\30\1\uffff\1\21\6\uffff\1\13\1\2\3\uffff\1\12\2\uffff\1\4\3\uffff"+
        "\1\17\2\uffff\1\32\6\uffff\1\24\1\35\3\uffff\1\33\3\uffff\1\1\1"+
        "\uffff\1\6\1\10\1\7\1\5\1\16\1\22\1\uffff\1\31\1\uffff\1\23\1\15";
    static final String DFA5_specialS =
        "\1\0\u00e0\uffff}>";
    static final String[] DFA5_transitionS = {
            "\11\36\2\35\2\36\1\35\22\36\1\35\1\22\6\36\1\27\1\30\1\36\1"+
            "\23\1\36\1\24\1\36\1\34\12\32\1\36\1\31\1\17\1\21\1\20\2\36"+
            "\32\33\4\36\1\33\1\36\1\2\1\16\1\12\1\4\1\15\1\6\5\33\1\10\1"+
            "\1\1\14\1\7\1\11\1\33\1\3\1\5\1\13\6\33\1\25\1\36\1\26\uff82"+
            "\36",
            "\1\40\3\uffff\1\37",
            "\1\43\11\uffff\1\42",
            "\1\45\7\uffff\1\46\13\uffff\1\44",
            "\1\47",
            "\1\51\3\uffff\1\50\13\uffff\1\52",
            "\1\53",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\22\41\1\54\2\41\1"+
            "\55\4\41",
            "\1\57",
            "\1\60\3\uffff\1\62\11\uffff\1\61",
            "\1\64\15\uffff\1\63",
            "\1\65",
            "\1\66",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\22\41\1\67\7\41",
            "\1\71",
            "\1\72",
            "\1\74",
            "\1\76",
            "\1\77",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\110",
            "",
            "",
            "\1\112",
            "\1\113",
            "",
            "\1\114",
            "\1\115",
            "\1\116",
            "\1\117",
            "\1\120\11\uffff\1\123\2\uffff\1\121\5\uffff\1\122",
            "\1\125\2\uffff\1\124",
            "\1\126",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\3\41\1\130\26\41",
            "\1\132",
            "\1\133",
            "\1\134",
            "",
            "\1\135",
            "\1\136",
            "\1\137",
            "\1\140",
            "\1\141",
            "\1\142",
            "\1\143",
            "\1\145\3\uffff\1\144",
            "\1\146",
            "",
            "\1\147",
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
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\150",
            "\1\151",
            "\1\152",
            "\1\153",
            "\1\154",
            "\1\155",
            "\1\156",
            "\1\157",
            "\1\160",
            "\1\161",
            "\1\162",
            "\1\163",
            "\1\164",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\1\166",
            "\1\167",
            "\1\170",
            "\1\171",
            "\1\172",
            "\1\173",
            "\1\174",
            "\1\175",
            "\1\176",
            "\1\177",
            "\1\u0080",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u0083",
            "\1\u0084",
            "\1\u0085",
            "\1\u0086",
            "\1\u0087",
            "\1\u0088",
            "\1\u0089",
            "\1\u008a",
            "\1\u008b",
            "\1\u008c",
            "\1\u008d",
            "\1\u008e",
            "\1\u008f",
            "\1\u0090",
            "",
            "\1\u0091",
            "\1\u0092",
            "\1\u0093",
            "\1\u0094",
            "\1\u0095",
            "\1\u0096",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u0098",
            "\1\u0099",
            "\1\u009a",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "",
            "\1\u009c",
            "\1\u009d",
            "\1\u009e",
            "\1\u009f",
            "\1\u00a0",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00a2",
            "\1\u00a3",
            "\1\u00a4",
            "\1\u00a5",
            "\1\u00a6",
            "\1\u00a7",
            "\1\u00a8",
            "\1\u00a9",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00ab",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00ad",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00af",
            "",
            "\1\u00b0",
            "\1\u00b1",
            "\1\u00b2",
            "",
            "\1\u00b3",
            "\1\u00b4",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00b7",
            "",
            "\1\u00b8",
            "\1\u00b9",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00bb",
            "\1\u00bc",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00be",
            "\1\u00bf",
            "",
            "\1\u00c0",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\1\u00c2",
            "\1\u00c3",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00c5",
            "\1\u00c6",
            "\1\u00c7",
            "",
            "",
            "\1\u00c8",
            "\1\u00c9",
            "\1\u00ca",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\1\u00cd",
            "\1\u00ce",
            "\1\u00cf",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00d1",
            "",
            "\1\u00d2",
            "\1\u00d3",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00d5",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "\1\u00dc",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\1\u00de",
            "",
            "",
            "",
            "",
            "",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            "\12\41\7\uffff\32\41\4\uffff\1\41\1\uffff\32\41",
            "",
            ""
    };

    static final short[] DFA5_eot = DFA.unpackEncodedString(DFA5_eotS);
    static final short[] DFA5_eof = DFA.unpackEncodedString(DFA5_eofS);
    static final char[] DFA5_min = DFA.unpackEncodedStringToUnsignedChars(DFA5_minS);
    static final char[] DFA5_max = DFA.unpackEncodedStringToUnsignedChars(DFA5_maxS);
    static final short[] DFA5_accept = DFA.unpackEncodedString(DFA5_acceptS);
    static final short[] DFA5_special = DFA.unpackEncodedString(DFA5_specialS);
    static final short[][] DFA5_transition;

    static {
        int numStates = DFA5_transitionS.length;
        DFA5_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA5_transition[i] = DFA.unpackEncodedString(DFA5_transitionS[i]);
        }
    }

    class DFA5 extends DFA {

        public DFA5(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 5;
            this.eot = DFA5_eot;
            this.eof = DFA5_eof;
            this.min = DFA5_min;
            this.max = DFA5_max;
            this.accept = DFA5_accept;
            this.special = DFA5_special;
            this.transition = DFA5_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( MISSIONE | AVANZA | RUOTA | DESTRA | SINISTRA | RACCOGLI | DEPOSITA | RICARICA | FERMA | RIPETI | MENTRE | SE | ALTRIMENTI | OSTACOLO | LIBERO | SU | PACCO | CONSEGNA | TRASPORTA | RIVOLTO | NORD | SUD | EST | OVEST | BATTERIA | CARICO | PORTATA | PESO | RIMASTI | NON | E | O | LE | GE | LT | GT | EQ | NE | PLUS | MINUS | LBRACE | RBRACE | LPAREN | RPAREN | SC | INT | ID | COMMENT | WS | ERROR );";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            IntStream input = _input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA5_0 = input.LA(1);

                        s = -1;
                        if ( (LA5_0=='m') ) {s = 1;}

                        else if ( (LA5_0=='a') ) {s = 2;}

                        else if ( (LA5_0=='r') ) {s = 3;}

                        else if ( (LA5_0=='d') ) {s = 4;}

                        else if ( (LA5_0=='s') ) {s = 5;}

                        else if ( (LA5_0=='f') ) {s = 6;}

                        else if ( (LA5_0=='o') ) {s = 7;}

                        else if ( (LA5_0=='l') ) {s = 8;}

                        else if ( (LA5_0=='p') ) {s = 9;}

                        else if ( (LA5_0=='c') ) {s = 10;}

                        else if ( (LA5_0=='t') ) {s = 11;}

                        else if ( (LA5_0=='n') ) {s = 12;}

                        else if ( (LA5_0=='e') ) {s = 13;}

                        else if ( (LA5_0=='b') ) {s = 14;}

                        else if ( (LA5_0=='<') ) {s = 15;}

                        else if ( (LA5_0=='>') ) {s = 16;}

                        else if ( (LA5_0=='=') ) {s = 17;}

                        else if ( (LA5_0=='!') ) {s = 18;}

                        else if ( (LA5_0=='+') ) {s = 19;}

                        else if ( (LA5_0=='-') ) {s = 20;}

                        else if ( (LA5_0=='{') ) {s = 21;}

                        else if ( (LA5_0=='}') ) {s = 22;}

                        else if ( (LA5_0=='(') ) {s = 23;}

                        else if ( (LA5_0==')') ) {s = 24;}

                        else if ( (LA5_0==';') ) {s = 25;}

                        else if ( ((LA5_0 >= '0' && LA5_0 <= '9')) ) {s = 26;}

                        else if ( ((LA5_0 >= 'A' && LA5_0 <= 'Z')||LA5_0=='_'||(LA5_0 >= 'g' && LA5_0 <= 'k')||LA5_0=='q'||(LA5_0 >= 'u' && LA5_0 <= 'z')) ) {s = 27;}

                        else if ( (LA5_0=='/') ) {s = 28;}

                        else if ( ((LA5_0 >= '\t' && LA5_0 <= '\n')||LA5_0=='\r'||LA5_0==' ') ) {s = 29;}

                        else if ( ((LA5_0 >= '\u0000' && LA5_0 <= '\b')||(LA5_0 >= '\u000B' && LA5_0 <= '\f')||(LA5_0 >= '\u000E' && LA5_0 <= '\u001F')||(LA5_0 >= '\"' && LA5_0 <= '\'')||LA5_0=='*'||LA5_0==','||LA5_0=='.'||LA5_0==':'||(LA5_0 >= '?' && LA5_0 <= '@')||(LA5_0 >= '[' && LA5_0 <= '^')||LA5_0=='`'||LA5_0=='|'||(LA5_0 >= '~' && LA5_0 <= '\uFFFF')) ) {s = 30;}

                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 5, _s, input);
            error(nvae);
            throw nvae;
        }

    }
 

}