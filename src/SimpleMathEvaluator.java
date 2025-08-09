import java.util.*;
import java.util.regex.*;

public class SimpleMathEvaluator {
    private final Map<String, String> variables;

    public SimpleMathEvaluator(Map<String, String> variables) {
        this.variables = variables;
    }

    public double evaluate(String expr) {
        expr = expr.replaceAll("\\s+", "");
        expr = substituteVariables(expr);
        expr = evaluateFunctions(expr);
        return evalExpression(expr);
    }

    private String substituteVariables(String expr) {
        for (Map.Entry<String, String> entry : variables.entrySet()) {
            expr = expr.replaceAll("\\b" + Pattern.quote(entry.getKey()) + "\\b", entry.getValue());
        }
        return expr;
    }

    private String evaluateFunctions(String expr) {
        Pattern sqrtPattern = Pattern.compile("sqrt\\(([^()]+)\\)");
        Matcher matcher;
        while ((matcher = sqrtPattern.matcher(expr)).find()) {
            double value = evalExpression(matcher.group(1));
            expr = matcher.replaceFirst(String.valueOf(Math.sqrt(value)));
        }
        return expr;
    }

    private double evalExpression(String expr) {
        return new Object() {
            int pos = -1, ch;
            void nextChar() { ch = (++pos < expr.length()) ? expr.charAt(pos) : -1; }
            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expr.length()) throw new RuntimeException("Unexpected: " + (char) ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                while (true) {
                    if      (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                while (true) {
                    if      (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(expr.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char) ch);
                }

                return x;
            }
        }.parse();
    }
}
