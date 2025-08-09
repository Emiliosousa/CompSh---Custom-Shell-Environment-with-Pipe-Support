import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.IOException;

public class CompShMain {
    public static void main(String[] args) {
        String filename = "../examples/des03.csh";
        if (args.length > 0) {
            filename = args[0];
        }

        try {
            CharStream input = CharStreams.fromFileName(filename);

            CompShLexer lexer = new CompShLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            CompShParser parser = new CompShParser(tokens);

            ParseTree tree = parser.prog();

            // Semantic analysis
            CompShSemanticVisitor semanticVisitor = new CompShSemanticVisitor();
            semanticVisitor.visit(tree);
            System.out.println("Semantic analysis: pass");

            // Execution
            CompShExecutorVisitor executor = new CompShExecutorVisitor();
            String output = executor.visit(tree);
            if (output != null && !output.isEmpty()) {
                System.out.println(output);
            }

        } catch (RuntimeException e) {
            System.err.println("Semantic analysis: failed - Error: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}