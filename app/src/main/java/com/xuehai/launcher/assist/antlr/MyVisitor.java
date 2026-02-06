package com.xuehai.launcher.assist.antlr;

import com.xuehai.launcher.assist.AssistInstruction;
import com.xuehai.launcher.assist.antlr.ZAZEParser;
import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.zaze.utils.ReflectUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.antlr.v4.runtime.tree.TerminalNode;

public class MyVisitor extends ZAZEBaseVisitor<Object> {
    private final AssistFunc assistFunc;
    private final Map<String, Object> valMap = new HashMap();
    private final boolean showLog = true;

    public MyVisitor(AssistInstruction assistInstruction) {
        this.assistFunc = new AssistFunc(assistInstruction);
    }

    private AssistTaskResult dealResult(Object obj, AssistTaskResult assistTaskResult) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                dealResult(it.next(), assistTaskResult);
            }
        } else {
            List<String> content = assistTaskResult.getContent();
            if (content == null) {
                content = new ArrayList<>();
            }
            if (obj != null) {
                if (obj instanceof AssistTaskResult) {
                    AssistTaskResult assistTaskResult2 = (AssistTaskResult) obj;
                    assistTaskResult.addResources(assistTaskResult2.getResources());
                    content.addAll(assistTaskResult2.getContent());
                } else if (obj instanceof String) {
                    content.add((String) obj);
                } else {
                    content.add(obj.toString());
                }
            }
            assistTaskResult.setContent(content);
        }
        return assistTaskResult;
    }

    @Override
    public List<Object> visitArgumentList(ZAZEParser.ArgumentListContext argumentListContext) {
        ArrayList arrayList = new ArrayList();
        if (argumentListContext != null) {
            System.out.println("visitArgumentList : " + argumentListContext.getText());
            Iterator<ZAZEParser.ExpressionContext> it = argumentListContext.expression().iterator();
            while (it.hasNext()) {
                Object objVisitExpression = visitExpression(it.next());
                if (objVisitExpression != null) {
                    arrayList.add(objVisitExpression);
                }
            }
        }
        return arrayList;
    }

    @Override
    public Object visitAssignStatement(ZAZEParser.AssignStatementContext assignStatementContext) {
        System.out.println("visitAssignStatement : " + assignStatementContext.getText());
        if (assignStatementContext.getText().isEmpty()) {
            return null;
        }
        this.valMap.put(assignStatementContext.Identifier().getText(), visitExpression(assignStatementContext.expression()));
        return null;
    }

    @Override
    public List<Object> visitBlockStatement(ZAZEParser.BlockStatementContext blockStatementContext) {
        ArrayList arrayList = new ArrayList();
        Iterator<ZAZEParser.StatementContext> it = blockStatementContext.statement().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().accept(this));
        }
        return arrayList;
    }

    @Override
    public Object visitExpression(ZAZEParser.ExpressionContext expressionContext) {
        return super.visitExpression(expressionContext);
    }

    @Override
    public Object visitFunctionStatement(ZAZEParser.FunctionStatementContext functionStatementContext) {
        Object objExecuteMethod;
        System.out.println("visitFunctionStatement : " + functionStatementContext.getText());
        try {
            objExecuteMethod = ReflectUtil.executeMethod(this.assistFunc, functionStatementContext.Identifier().getText(), visitQuoteExpr(functionStatementContext.quoteExpr()).toArray());
        } catch (Exception e) {
            e.printStackTrace();
            objExecuteMethod = e;
        }
        String str = functionStatementContext.getText() + ":";
        if (objExecuteMethod != null) {
            return str + objExecuteMethod.toString();
        }
        return str + "true";
    }

    @Override
    public List<Object> visitLoopStatement(ZAZEParser.LoopStatementContext loopStatementContext) {
        System.out.println("visitLoopStatement : " + loopStatementContext.getText());
        ArrayList arrayList = new ArrayList();
        List<Object> listVisitQuoteExpr = visitQuoteExpr(loopStatementContext.quoteExpr());
        if (listVisitQuoteExpr.size() == 1) {
            Object obj = listVisitQuoteExpr.get(0);
            if (obj instanceof Integer) {
                for (int i = 0; i < ((Integer) obj).intValue(); i++) {
                    arrayList.addAll(visitBlockStatement(loopStatementContext.blockStatement()));
                }
            } else {
                arrayList.add(new NumberFormatException("参数类型错误！"));
            }
        } else {
            arrayList.add(new IllegalArgumentException("参数错误！"));
        }
        return arrayList;
    }

    @Override
    public AssistTaskResult visitProg(ZAZEParser.ProgContext progContext) {
        AssistTaskResult assistTaskResult = new AssistTaskResult();
        int childCount = progContext.getChildCount();
        for (int i = 0; i < childCount; i++) {
            dealResult(progContext.getChild(i).accept(this), assistTaskResult);
        }
        assistTaskResult.setResult(1);
        return assistTaskResult;
    }

    @Override
    public List<Object> visitQuoteExpr(ZAZEParser.QuoteExprContext quoteExprContext) {
        System.out.println("visitQuoteExpr : " + quoteExprContext.getText());
        return visitArgumentList(quoteExprContext.argumentList());
    }

    @Override
    public Object visitVariableExpression(ZAZEParser.VariableExpressionContext variableExpressionContext) {
        TerminalNode terminalNodeINT = variableExpressionContext.INT();
        if (terminalNodeINT != null) {
            return Integer.valueOf(Integer.parseInt(terminalNodeINT.getText()));
        }
        TerminalNode terminalNodeIdentifier = variableExpressionContext.Identifier();
        if (terminalNodeIdentifier != null) {
            return this.valMap.get(terminalNodeIdentifier.getText());
        }
        TerminalNode terminalNodeBooleanLiteral = variableExpressionContext.BooleanLiteral();
        if (terminalNodeBooleanLiteral != null) {
            return Boolean.valueOf(Boolean.parseBoolean(terminalNodeBooleanLiteral.getText()));
        }
        TerminalNode terminalNodeStringLiteral = variableExpressionContext.StringLiteral();
        return terminalNodeStringLiteral != null ? terminalNodeStringLiteral.getText().replaceAll("\"", "") : super.visitVariableExpression(variableExpressionContext);
    }
}
