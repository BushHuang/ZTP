package org.antlr.v4.runtime.tree.pattern;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.xpath.XPath;

public class ParseTreePattern {
    private final ParseTreePatternMatcher matcher;
    private final String pattern;
    private final int patternRuleIndex;
    private final ParseTree patternTree;

    public ParseTreePattern(ParseTreePatternMatcher parseTreePatternMatcher, String str, int i, ParseTree parseTree) {
        this.matcher = parseTreePatternMatcher;
        this.patternRuleIndex = i;
        this.pattern = str;
        this.patternTree = parseTree;
    }

    public List<ParseTreeMatch> findAll(ParseTree parseTree, String str) {
        Collection<ParseTree> collectionFindAll = XPath.findAll(parseTree, str, this.matcher.getParser());
        ArrayList arrayList = new ArrayList();
        Iterator<ParseTree> it = collectionFindAll.iterator();
        while (it.hasNext()) {
            ParseTreeMatch parseTreeMatchMatch = match(it.next());
            if (parseTreeMatchMatch.succeeded()) {
                arrayList.add(parseTreeMatchMatch);
            }
        }
        return arrayList;
    }

    public ParseTreePatternMatcher getMatcher() {
        return this.matcher;
    }

    public String getPattern() {
        return this.pattern;
    }

    public int getPatternRuleIndex() {
        return this.patternRuleIndex;
    }

    public ParseTree getPatternTree() {
        return this.patternTree;
    }

    public ParseTreeMatch match(ParseTree parseTree) {
        return this.matcher.match(parseTree, this);
    }

    public boolean matches(ParseTree parseTree) {
        return this.matcher.match(parseTree, this).succeeded();
    }
}
