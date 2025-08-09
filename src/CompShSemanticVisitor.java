import java.util.*;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;


@SuppressWarnings("CheckReturnValue")
public class CompShSemanticVisitor extends CompShBaseVisitor<String> {

    private final Map<String, String> symbolTable = new HashMap<>();

    @Override
    public String visitVarDecl(CompShParser.VarDeclContext ctx) {
        String type = ctx.TYPE().getText();

        for (TerminalNode id : ctx.idList().ID()) {
            String varName = id.getText();

            if (symbolTable.containsKey(varName)) {
                throw new RuntimeException("Variable already declared: " + varName);
            }

            symbolTable.put(varName, type);
        }

        return null;
    }


    @Override
    public String visitStoreOp(CompShParser.StoreOpContext ctx) {
    String varName = ctx.ID().getText();
    String type;

    if (ctx.TYPE() != null) {
        type = ctx.TYPE().getText();
    } else {
        // Intentar inferir el tipo desde el comando anterior en el pipeline
        type = "unknown";
        ParseTree parent = ctx.getParent();
        if (parent instanceof CompShParser.PipeChainContext pipeCtx) {
            int idx = pipeCtx.children.indexOf(ctx);
            if (idx > 0) {
                for (int i = idx - 1; i >= 0; i--) {
                    ParseTree maybeCmd = pipeCtx.getChild(i);
                    if (maybeCmd instanceof CompShParser.CommandOrOpContext cmd) {
                        String inferred = visit(cmd);
                        if (inferred != null && !inferred.equals("unknown")) {
                            type = inferred;
                        }
                        break;
                    }
                }
            }
        }
    }

    // Evitar sobrescribir con unknown
    if (!type.equals("unknown")) {
        symbolTable.put(varName, type);
    }

    return type;
}


    @Override
    public String visitExprCommand(CompShParser.ExprCommandContext ctx) {
    String tipo = visit(ctx.expr());
    return tipo;
}


    @Override
public String visitVarExpr(CompShParser.VarExprContext ctx) {
    String varName = ctx.ID().getText();
    String tipo = symbolTable.getOrDefault(varName, "unknown");
    return tipo;
}


    @Override
    public String visitStringExpr(CompShParser.StringExprContext ctx) {
        return "text";
    }

    @Override
    public String visitIntExpr(CompShParser.IntExprContext ctx) {
        return "integer";
    }

    @Override
    public String visitRealExpr(CompShParser.RealExprContext ctx) {
        return "real";
    }

    @Override
    public String visitAddSubExpr(CompShParser.AddSubExprContext ctx) {
    String leftType = visit(ctx.expr(0));
    String rightType = visit(ctx.expr(1));


    if (leftType.equals("integer") && rightType.equals("integer")) {
    return "integer";
} else if (leftType.equals("real") && rightType.equals("real")) {
    return "real";
} else if (leftType.equals("text") || rightType.equals("text")) {
    return "text"; // Permitir concatenación
} else {
    throw new RuntimeException("Error on sum/subtract: " + leftType + " vs " + rightType);
}
    }


    @Override
    public String visitStdoutOp(CompShParser.StdoutOpContext ctx) {
        // Lógica para escribir en stdout
        return visitChildren(ctx);
    }

    @Override
    public String visitNewlineLiteral(CompShParser.NewlineLiteralContext ctx) {
        return "text";
    }

    @Override
    public String visitAtomExpr(CompShParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitParenExpr(CompShParser.ParenExprContext ctx) {
        return visit(ctx.expr());
    }
@Override
public String visitMulDivExpr(CompShParser.MulDivExprContext ctx) {
    String left = visit(ctx.expr(0));
    String right = visit(ctx.expr(1));

    if (left.equals("text") || right.equals("text")) {
        throw new RuntimeException("Cannot perform * or / on text values.");
    }

    if (!left.equals(right)) {
        if ((left.equals("integer") && right.equals("real")) ||
            (left.equals("real") && right.equals("integer"))) {
            return "real";
        }
        throw new RuntimeException("Error on multiplication/division: " + left + " vs " + right);
    }

    return left;
}


    @Override
    public String visitStderrOp(CompShParser.StderrOpContext ctx) {
        // Lógica para escribir en stderr
        return visitChildren(ctx);
    }

    @Override
    public String visitTypeCastExpr(CompShParser.TypeCastExprContext ctx) {
        String targetType = ctx.TYPE().getText();
        String sourceType = visit(ctx.expr());

        // Opção: permitir todas as conversões entre text, integer, real
        if (!List.of("text", "integer", "real").contains(targetType) ||
           !List.of("text", "integer", "real").contains(sourceType)) {
           throw new RuntimeException("Invalid conversion between " + sourceType + " and " + targetType);
        }

        return targetType;
    }

    //@Override
    //public String visitBoolExpr(CompShParser.BoolExprContext ctx) {
        //String left = visit(ctx.expr(0));
        //String right = visit(ctx.expr(1));

        // Apenas permite comparação entre tipos numéricos ou texto iguais
        //if (!left.equals(right)) {
        //    throw new RuntimeException("Comparação entre tipos incompatíveis: " + left + " e " + right);
        //}

        //return "bool";
    //}

    @Override
    public String visitIfStmt(CompShParser.IfStmtContext ctx) {
        String condType = visit(ctx.boolExpr());

        if (!condType.equals("boolean")) {
            throw new RuntimeException("An 'if' expression must be boolean");
        }

        visit(ctx.stat(0)); // bloco 'then'

        if (ctx.stat().size() > 1) {
            visit(ctx.stat(1)); // bloco 'else'
        }

        return null;
    }

    @Override
    public String visitLoopStmt(CompShParser.LoopStmtContext ctx) {
        for (CompShParser.StatContext s : ctx.stat()) {
            visit(s);
        }
        return null;
    }

    @Override
    public String visitLoopWhileStmt(CompShParser.LoopWhileStmtContext ctx) {
        String condType = visit(ctx.boolExpr());
        if (!condType.equals("boolean")) {
            throw new RuntimeException("A loop while expression must be boolean");
        }

        for (CompShParser.StatContext s : ctx.stat()) {
            visit(s);
        }

        return null;
    }

    @Override
    public String visitLoopUntilStmt(CompShParser.LoopUntilStmtContext ctx) {
        for (CompShParser.StatContext s : ctx.stat()) {
            visit(s);
        }

        String condType = visit(ctx.boolExpr());
        if (!condType.equals("boolean")) {
            throw new RuntimeException("A loop until expression must be boolean");
        }

        return null;
    }

    @Override
    public String visitLoopWhileUntilStmt(CompShParser.LoopWhileUntilStmtContext ctx) {
        String cond1 = visit(ctx.boolExpr(0));
        String cond2 = visit(ctx.boolExpr(1));

        if (!cond1.equals("boolean") || !cond2.equals("bool")) {
            throw new RuntimeException("A while-until condition must be boolean");
        }

        for (CompShParser.StatContext s : ctx.stat()) {
            visit(s);
        }

        return null;
    }

    @Override
    public String visitLoopMiddleStmt(CompShParser.LoopMiddleStmtContext ctx) {
        // Primeiro bloco (antes do 'while')
        for (int i = 0; i < ctx.stat().size() - 1; i++) {
            visit(ctx.stat(i));
        }

        // Verificar condição
        String cond = visit(ctx.boolExpr());
        if (!cond.equals("boolean")) {
            throw new RuntimeException("A loop expression must be boolean");
        }

        // Segundo bloco (após o 'do')
        visit(ctx.stat(ctx.stat().size() - 1));

        return null;
    }

    //////////////

    @Override
    public String visitAndExpr(CompShParser.AndExprContext ctx) {
        String left = visit(ctx.boolExpr(0));
        String right = visit(ctx.boolExpr(1));
        if (!left.equals("boolean") || !right.equals("boolean")) {
            throw new RuntimeException("Erro de tipo em expressão 'and'");
        }
        return "boolean";
    }

    @Override
    public String visitOrExpr(CompShParser.OrExprContext ctx) {
        String left = visit(ctx.boolExpr(0));
        String right = visit(ctx.boolExpr(1));
        if (!left.equals("boolean") || !right.equals("boolean")) {
            throw new RuntimeException("Erro de tipo em expressão 'or'");
        }
        return "boolean";
    }

    @Override
    public String visitNotExpr(CompShParser.NotExprContext ctx) {
        String val = visit(ctx.boolExpr());
        if (!val.equals("boolean")) {
            throw new RuntimeException("Erro de tipo em expressão 'not'");
        }
        return "boolean";
    }

    @Override
    public String visitCompExpr(CompShParser.CompExprContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));

        if (!left.equals(right)) {
            if ((left.equals("integer") && right.equals("real")) ||
                (left.equals("real") && right.equals("integer"))) {
                return "boolean"; // Comparação válida entre tipos numéricos
            }
            throw new RuntimeException("Comparação entre tipos incompatíveis: " + left + " e " + right);
        }

        return "boolean";
    }


    @Override
    public String visitTrueLiteral(CompShParser.TrueLiteralContext ctx) {
        return "boolean";
    }

    @Override
    public String visitFalseLiteral(CompShParser.FalseLiteralContext ctx) {
        return "boolean";
    }

    @Override
    public String visitParenBoolExpr(CompShParser.ParenBoolExprContext ctx) {
        return visit(ctx.boolExpr());
    }

    @Override
    public String visitPipeChain(CompShParser.PipeChainContext ctx) {
    // Visita todos los comandos del pipeline para asegurar ejecución
        for (CompShParser.CommandOrOpContext cmd : ctx.commandOrOp()) {
            visit(cmd);  // ejecuta efectos secundarios como store in
        }

        // Ahora analizamos las conexiones entre los pipes
        String result = null;  // ✅ ← Declaración aquí
        for (int i = 1; i < ctx.commandOrOp().size(); i++) {
            CompShParser.CommandOrOpContext from = ctx.commandOrOp(i - 1);
            CompShParser.CommandOrOpContext to = ctx.commandOrOp(i);
            ParseTree op = ctx.pipeOp(i - 1);

            String fromText = from.getText();

            // VERIFICAÇÃO DE TIPO: só se for uma variável
            if (symbolTable.containsKey(fromText)) {
                String type = symbolTable.get(fromText);
                if (!type.equals("program")) {
                    throw new RuntimeException("Variável " + fromText + " não é do tipo program");
                }
            }

            result = visit(to);
        }

        return result;
    }

    @Override
    public String visitListExpr(CompShParser.ListExprContext ctx) {
        for (ParseTree child : ctx.exprList().children) {
            if (child instanceof CompShParser.ExprContext) {
                String type = visit(child);
                if (!type.equals("text")) {
                    throw new RuntimeException("Listas só podem conter elementos do tipo text");
                }
            }
        }
        return "list";
    }

    @Override
    public String visitGrepCommand(CompShParser.GrepCommandContext ctx) {
        String patternType = visit(ctx.expr());
        if (!patternType.equals("text")) {
            throw new RuntimeException("O argumento de grep deve ser texto");
        }
        return "program";
    }

    @Override
    public String visitPrefixCommand(CompShParser.PrefixCommandContext ctx) {
        String prefixType = visit(ctx.expr());
        if (!prefixType.equals("text")) {
            throw new RuntimeException("Prefixo deve ser texto");
        }
        return "program";
    }

    @Override
    public String visitSuffixCommand(CompShParser.SuffixCommandContext ctx) {
        String suffixType = visit(ctx.expr());
        if (!suffixType.equals("text")) {
            throw new RuntimeException("Sufixo deve ser texto");
        }
        return "program";
    }

    @Override
    public String visitRedirExpr(CompShParser.RedirExprContext ctx) {
        String leftType = visit(ctx.expr(0));
        String rightType = visit(ctx.expr(1));

        if (!leftType.equals("text") || !rightType.equals("text")) {
            throw new RuntimeException("Redireções devem ter texto dos dois lados (ex: \"&\" ^ \"|\")");
        }

        return "program";
    }
    @Override
    public String visitInputStore(CompShParser.InputStoreContext ctx) {
        String varName = ctx.ID().getText();
        String type = ctx.TYPE() != null ? ctx.TYPE().getText() : "unknown";

        symbolTable.put(varName, type);

        return null;
    }


    @Override
    public String visitExecVarCommand(CompShParser.ExecVarCommandContext ctx) {
        String varName = ctx.ID().getText();
        if (!symbolTable.containsKey(varName)) {
            throw new RuntimeException("Variable not declared: " + varName);
        }
        String type = symbolTable.get(varName);
        if (!type.equals("text")) {
            throw new RuntimeException("Only text variables can be executed as commands");
        }
        return "program"; // 👈 MUY IMPORTANTE
    }

    

}

