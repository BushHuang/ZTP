package com.xuehai.launcher.assist.antlr;

import com.xuehai.launcher.assist.AssistInstruction;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;

public class Main {
    private static void execute(String str) throws RecognitionException {
        Object objVisit = new MyVisitor(new AssistInstruction()).visit(new ZAZEParser(new CommonTokenStream(new ZAZELexer(CharStreams.fromString(str)))).prog());
        System.out.println("execute result : " + objVisit);
    }

    public static void main(String[] strArr) throws Exception {
        execute("a = 2\nloop(a) {\n\ttest()\n}\n");
    }
}
