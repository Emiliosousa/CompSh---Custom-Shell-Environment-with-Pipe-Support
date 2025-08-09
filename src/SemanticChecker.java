import java.util.HashSet;
import java.util.Set;
import org.antlr.v4.runtime.tree.TerminalNode;

public class SemanticChecker extends CompShBaseListener {

    private final Set<String> declaredVars = new HashSet<>();

    @Override
    public void enterVarDecl(CompShParser.VarDeclContext ctx) {
        for (TerminalNode id : ctx.idList().ID()) {
            String varName = id.getText();
            declaredVars.add(varName);
            System.out.println("Declarada em SemanticChecker: " + varName);
        }
    }

    @Override
    public void enterVarExpr(CompShParser.VarExprContext ctx) {
        String varName = ctx.ID().getText();
        if (!declaredVars.contains(varName)) {
            System.err.println("Semantic error: variable '" + varName + "' has not declared.");
        }
    }

    // Opcional: verifica usos em atribuições ou execuções
    @Override
    public void enterStoreOp(CompShParser.StoreOpContext ctx) {
        String varName = ctx.ID().getText();
        String type = ctx.TYPE() != null ? ctx.TYPE().getText() : "unknown";

        declaredVars.add(varName); // ✅ Marca la variable como declarada

        System.out.println("Declarada via store: " + varName + " : " + type);
    }

}