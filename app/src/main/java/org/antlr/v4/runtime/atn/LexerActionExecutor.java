package org.antlr.v4.runtime.atn;

import java.util.Arrays;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.misc.MurmurHash;

public class LexerActionExecutor {
    private final int hashCode;
    private final LexerAction[] lexerActions;

    public LexerActionExecutor(LexerAction[] lexerActionArr) {
        this.lexerActions = lexerActionArr;
        int iInitialize = MurmurHash.initialize();
        for (LexerAction lexerAction : lexerActionArr) {
            iInitialize = MurmurHash.update(iInitialize, lexerAction);
        }
        this.hashCode = MurmurHash.finish(iInitialize, lexerActionArr.length);
    }

    public static LexerActionExecutor append(LexerActionExecutor lexerActionExecutor, LexerAction lexerAction) {
        if (lexerActionExecutor == null) {
            return new LexerActionExecutor(new LexerAction[]{lexerAction});
        }
        LexerAction[] lexerActionArr = lexerActionExecutor.lexerActions;
        LexerAction[] lexerActionArr2 = (LexerAction[]) Arrays.copyOf(lexerActionArr, lexerActionArr.length + 1);
        lexerActionArr2[lexerActionArr2.length - 1] = lexerAction;
        return new LexerActionExecutor(lexerActionArr2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LexerActionExecutor)) {
            return false;
        }
        LexerActionExecutor lexerActionExecutor = (LexerActionExecutor) obj;
        return this.hashCode == lexerActionExecutor.hashCode && Arrays.equals(this.lexerActions, lexerActionExecutor.lexerActions);
    }

    public void execute(Lexer lexer, CharStream charStream, int i) {
        int iIndex = charStream.index();
        boolean z = false;
        try {
            LexerAction[] lexerActionArr = this.lexerActions;
            int length = lexerActionArr.length;
            boolean z2 = false;
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    LexerAction action = lexerActionArr[i2];
                    if (action instanceof LexerIndexedCustomAction) {
                        int offset = ((LexerIndexedCustomAction) action).getOffset() + i;
                        charStream.seek(offset);
                        action = ((LexerIndexedCustomAction) action).getAction();
                        z2 = offset != iIndex;
                    } else if (action.isPositionDependent()) {
                        charStream.seek(iIndex);
                    }
                    action.execute(lexer);
                } catch (Throwable th) {
                    th = th;
                    z = z2;
                    if (z) {
                        charStream.seek(iIndex);
                    }
                    throw th;
                }
            }
            if (z2) {
                charStream.seek(iIndex);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public LexerActionExecutor fixOffsetBeforeMatch(int i) {
        LexerAction[] lexerActionArr = null;
        int i2 = 0;
        while (true) {
            LexerAction[] lexerActionArr2 = this.lexerActions;
            if (i2 >= lexerActionArr2.length) {
                break;
            }
            if (lexerActionArr2[i2].isPositionDependent()) {
                LexerAction[] lexerActionArr3 = this.lexerActions;
                if (!(lexerActionArr3[i2] instanceof LexerIndexedCustomAction)) {
                    if (lexerActionArr == null) {
                        lexerActionArr = (LexerAction[]) lexerActionArr3.clone();
                    }
                    lexerActionArr[i2] = new LexerIndexedCustomAction(i, this.lexerActions[i2]);
                }
            }
            i2++;
        }
        return lexerActionArr == null ? this : new LexerActionExecutor(lexerActionArr);
    }

    public LexerAction[] getLexerActions() {
        return this.lexerActions;
    }

    public int hashCode() {
        return this.hashCode;
    }
}
