package org.antlr.v4.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.misc.Interval;

public class TokenStreamRewriter {
    public static final String DEFAULT_PROGRAM_NAME = "default";
    public static final int MIN_TOKEN_INDEX = 0;
    public static final int PROGRAM_INIT_SIZE = 100;
    protected final Map<String, Integer> lastRewriteTokenIndexes;
    protected final Map<String, List<RewriteOperation>> programs;
    protected final TokenStream tokens;

    class InsertAfterOp extends InsertBeforeOp {
        public InsertAfterOp(int i, Object obj) {
            super(i + 1, obj);
        }
    }

    class InsertBeforeOp extends RewriteOperation {
        public InsertBeforeOp(int i, Object obj) {
            super(i, obj);
        }

        @Override
        public int execute(StringBuilder sb) {
            sb.append(this.text);
            if (TokenStreamRewriter.this.tokens.get(this.index).getType() != -1) {
                sb.append(TokenStreamRewriter.this.tokens.get(this.index).getText());
            }
            return this.index + 1;
        }
    }

    class ReplaceOp extends RewriteOperation {
        protected int lastIndex;

        public ReplaceOp(int i, int i2, Object obj) {
            super(i, obj);
            this.lastIndex = i2;
        }

        @Override
        public int execute(StringBuilder sb) {
            if (this.text != null) {
                sb.append(this.text);
            }
            return this.lastIndex + 1;
        }

        @Override
        public String toString() {
            if (this.text == null) {
                return "<DeleteOp@" + TokenStreamRewriter.this.tokens.get(this.index) + ".." + TokenStreamRewriter.this.tokens.get(this.lastIndex) + ">";
            }
            return "<ReplaceOp@" + TokenStreamRewriter.this.tokens.get(this.index) + ".." + TokenStreamRewriter.this.tokens.get(this.lastIndex) + ":\"" + this.text + "\">";
        }
    }

    public class RewriteOperation {
        protected int index;
        protected int instructionIndex;
        protected Object text;

        protected RewriteOperation(int i) {
            this.index = i;
        }

        protected RewriteOperation(int i, Object obj) {
            this.index = i;
            this.text = obj;
        }

        public int execute(StringBuilder sb) {
            return this.index;
        }

        public String toString() {
            String name = getClass().getName();
            return "<" + name.substring(name.indexOf(36) + 1, name.length()) + "@" + TokenStreamRewriter.this.tokens.get(this.index) + ":\"" + this.text + "\">";
        }
    }

    public TokenStreamRewriter(TokenStream tokenStream) {
        this.tokens = tokenStream;
        HashMap map = new HashMap();
        this.programs = map;
        map.put("default", new ArrayList(100));
        this.lastRewriteTokenIndexes = new HashMap();
    }

    private List<RewriteOperation> initializeProgram(String str) {
        ArrayList arrayList = new ArrayList(100);
        this.programs.put(str, arrayList);
        return arrayList;
    }

    protected String catOpText(Object obj, Object obj2) {
        return (obj != null ? obj.toString() : "") + (obj2 != null ? obj2.toString() : "");
    }

    public void delete(int i) {
        delete("default", i, i);
    }

    public void delete(int i, int i2) {
        delete("default", i, i2);
    }

    public void delete(String str, int i, int i2) {
        replace(str, i, i2, (Object) null);
    }

    public void delete(String str, Token token, Token token2) {
        replace(str, token, token2, (Object) null);
    }

    public void delete(Token token) {
        delete("default", token, token);
    }

    public void delete(Token token, Token token2) {
        delete("default", token, token2);
    }

    public void deleteProgram() {
        deleteProgram("default");
    }

    public void deleteProgram(String str) {
        rollback(str, 0);
    }

    protected <T extends RewriteOperation> List<? extends T> getKindOfOps(List<? extends RewriteOperation> list, Class<T> cls, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i && i2 < list.size(); i2++) {
            RewriteOperation rewriteOperation = list.get(i2);
            if (rewriteOperation != null && cls.isInstance(rewriteOperation)) {
                arrayList.add(cls.cast(rewriteOperation));
            }
        }
        return arrayList;
    }

    public int getLastRewriteTokenIndex() {
        return getLastRewriteTokenIndex("default");
    }

    protected int getLastRewriteTokenIndex(String str) {
        Integer num = this.lastRewriteTokenIndexes.get(str);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    protected List<RewriteOperation> getProgram(String str) {
        List<RewriteOperation> list = this.programs.get(str);
        return list == null ? initializeProgram(str) : list;
    }

    public String getText() {
        return getText("default", Interval.of(0, this.tokens.size() - 1));
    }

    public String getText(String str) {
        return getText(str, Interval.of(0, this.tokens.size() - 1));
    }

    public String getText(String str, Interval interval) {
        List<RewriteOperation> list = this.programs.get(str);
        int iExecute = interval.a;
        int size = interval.b;
        if (size > this.tokens.size() - 1) {
            size = this.tokens.size() - 1;
        }
        if (iExecute < 0) {
            iExecute = 0;
        }
        if (list == null || list.isEmpty()) {
            return this.tokens.getText(interval);
        }
        StringBuilder sb = new StringBuilder();
        Map<Integer, RewriteOperation> mapReduceToSingleOperationPerIndex = reduceToSingleOperationPerIndex(list);
        while (iExecute <= size && iExecute < this.tokens.size()) {
            RewriteOperation rewriteOperation = mapReduceToSingleOperationPerIndex.get(Integer.valueOf(iExecute));
            mapReduceToSingleOperationPerIndex.remove(Integer.valueOf(iExecute));
            Token token = this.tokens.get(iExecute);
            if (rewriteOperation == null) {
                if (token.getType() != -1) {
                    sb.append(token.getText());
                }
                iExecute++;
            } else {
                iExecute = rewriteOperation.execute(sb);
            }
        }
        if (size == this.tokens.size() - 1) {
            for (RewriteOperation rewriteOperation2 : mapReduceToSingleOperationPerIndex.values()) {
                if (rewriteOperation2.index >= this.tokens.size() - 1) {
                    sb.append(rewriteOperation2.text);
                }
            }
        }
        return sb.toString();
    }

    public String getText(Interval interval) {
        return getText("default", interval);
    }

    public final TokenStream getTokenStream() {
        return this.tokens;
    }

    public void insertAfter(int i, Object obj) {
        insertAfter("default", i, obj);
    }

    public void insertAfter(String str, int i, Object obj) {
        InsertAfterOp insertAfterOp = new InsertAfterOp(i, obj);
        List<RewriteOperation> program = getProgram(str);
        insertAfterOp.instructionIndex = program.size();
        program.add(insertAfterOp);
    }

    public void insertAfter(String str, Token token, Object obj) {
        insertAfter(str, token.getTokenIndex(), obj);
    }

    public void insertAfter(Token token, Object obj) {
        insertAfter("default", token, obj);
    }

    public void insertBefore(int i, Object obj) {
        insertBefore("default", i, obj);
    }

    public void insertBefore(String str, int i, Object obj) {
        InsertBeforeOp insertBeforeOp = new InsertBeforeOp(i, obj);
        List<RewriteOperation> program = getProgram(str);
        insertBeforeOp.instructionIndex = program.size();
        program.add(insertBeforeOp);
    }

    public void insertBefore(String str, Token token, Object obj) {
        insertBefore(str, token.getTokenIndex(), obj);
    }

    public void insertBefore(Token token, Object obj) {
        insertBefore("default", token, obj);
    }

    protected Map<Integer, RewriteOperation> reduceToSingleOperationPerIndex(List<RewriteOperation> list) {
        for (int i = 0; i < list.size(); i++) {
            RewriteOperation rewriteOperation = list.get(i);
            if (rewriteOperation != null && (rewriteOperation instanceof ReplaceOp)) {
                ReplaceOp replaceOp = (ReplaceOp) list.get(i);
                for (InsertBeforeOp insertBeforeOp : getKindOfOps(list, InsertBeforeOp.class, i)) {
                    if (insertBeforeOp.index == replaceOp.index) {
                        list.set(insertBeforeOp.instructionIndex, null);
                        StringBuilder sb = new StringBuilder();
                        sb.append(insertBeforeOp.text.toString());
                        sb.append(replaceOp.text != null ? replaceOp.text.toString() : "");
                        replaceOp.text = sb.toString();
                    } else if (insertBeforeOp.index > replaceOp.index && insertBeforeOp.index <= replaceOp.lastIndex) {
                        list.set(insertBeforeOp.instructionIndex, null);
                    }
                }
                for (ReplaceOp replaceOp2 : getKindOfOps(list, ReplaceOp.class, i)) {
                    if (replaceOp2.index < replaceOp.index || replaceOp2.lastIndex > replaceOp.lastIndex) {
                        boolean z = replaceOp2.lastIndex < replaceOp.index || replaceOp2.index > replaceOp.lastIndex;
                        if (replaceOp2.text == null && replaceOp.text == null && !z) {
                            list.set(replaceOp2.instructionIndex, null);
                            replaceOp.index = Math.min(replaceOp2.index, replaceOp.index);
                            replaceOp.lastIndex = Math.max(replaceOp2.lastIndex, replaceOp.lastIndex);
                            System.out.println("new rop " + replaceOp);
                        } else if (!z) {
                            throw new IllegalArgumentException("replace op boundaries of " + replaceOp + " overlap with previous " + replaceOp2);
                        }
                    } else {
                        list.set(replaceOp2.instructionIndex, null);
                    }
                }
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            RewriteOperation rewriteOperation2 = list.get(i2);
            if (rewriteOperation2 != null && (rewriteOperation2 instanceof InsertBeforeOp)) {
                InsertBeforeOp insertBeforeOp2 = (InsertBeforeOp) list.get(i2);
                for (InsertBeforeOp insertBeforeOp3 : getKindOfOps(list, InsertBeforeOp.class, i2)) {
                    if (insertBeforeOp3.index == insertBeforeOp2.index) {
                        if (InsertAfterOp.class.isInstance(insertBeforeOp3)) {
                            insertBeforeOp2.text = catOpText(insertBeforeOp3.text, insertBeforeOp2.text);
                            list.set(insertBeforeOp3.instructionIndex, null);
                        } else if (InsertBeforeOp.class.isInstance(insertBeforeOp3)) {
                            insertBeforeOp2.text = catOpText(insertBeforeOp2.text, insertBeforeOp3.text);
                            list.set(insertBeforeOp3.instructionIndex, null);
                        }
                    }
                }
                for (ReplaceOp replaceOp3 : getKindOfOps(list, ReplaceOp.class, i2)) {
                    if (insertBeforeOp2.index == replaceOp3.index) {
                        replaceOp3.text = catOpText(insertBeforeOp2.text, replaceOp3.text);
                        list.set(i2, null);
                    } else if (insertBeforeOp2.index >= replaceOp3.index && insertBeforeOp2.index <= replaceOp3.lastIndex) {
                        throw new IllegalArgumentException("insert op " + insertBeforeOp2 + " within boundaries of previous " + replaceOp3);
                    }
                }
            }
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < list.size(); i3++) {
            RewriteOperation rewriteOperation3 = list.get(i3);
            if (rewriteOperation3 != null) {
                if (map.get(Integer.valueOf(rewriteOperation3.index)) != null) {
                    throw new Error("should only be one op per index");
                }
                map.put(Integer.valueOf(rewriteOperation3.index), rewriteOperation3);
            }
        }
        return map;
    }

    public void replace(int i, int i2, Object obj) {
        replace("default", i, i2, obj);
    }

    public void replace(int i, Object obj) {
        replace("default", i, i, obj);
    }

    public void replace(String str, int i, int i2, Object obj) {
        if (i <= i2 && i >= 0 && i2 >= 0 && i2 < this.tokens.size()) {
            ReplaceOp replaceOp = new ReplaceOp(i, i2, obj);
            List<RewriteOperation> program = getProgram(str);
            replaceOp.instructionIndex = program.size();
            program.add(replaceOp);
            return;
        }
        throw new IllegalArgumentException("replace: range invalid: " + i + ".." + i2 + "(size=" + this.tokens.size() + ")");
    }

    public void replace(String str, Token token, Token token2, Object obj) {
        replace(str, token.getTokenIndex(), token2.getTokenIndex(), obj);
    }

    public void replace(Token token, Object obj) {
        replace("default", token, token, obj);
    }

    public void replace(Token token, Token token2, Object obj) {
        replace("default", token, token2, obj);
    }

    public void rollback(int i) {
        rollback("default", i);
    }

    public void rollback(String str, int i) {
        List<RewriteOperation> list = this.programs.get(str);
        if (list != null) {
            this.programs.put(str, list.subList(0, i));
        }
    }

    protected void setLastRewriteTokenIndex(String str, int i) {
        this.lastRewriteTokenIndexes.put(str, Integer.valueOf(i));
    }
}
