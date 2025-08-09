import java.util.*;
import java.util.concurrent.*;
import java.io.*;
import javax.script.*;
import org.antlr.v4.runtime.tree.TerminalNode;

public class CompShExecutorVisitor extends CompShBaseVisitor<String> {
    private final Map<String, String> variableStore = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    private final ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
    private String currentValue = null;
    private int lastExitCode = 0;
    private String lastErrorOutput = "";

    @Override
    public String visitProg(CompShParser.ProgContext ctx) {
        for (CompShParser.StatContext stat : ctx.stat()) {
            visit(stat);
        }
        return "";
    }

    @Override
    public String visitPipeChain(CompShParser.PipeChainContext ctx) {
        String input = currentValue;
        String result = null;
        String savedCurrentValue = currentValue;
        String stdoutValue = null;

        int cmdIndex = 0;
        int pipeIndex = 0;

        while (cmdIndex < ctx.commandOrOp().size()) {
            CompShParser.CommandOrOpContext cmd = ctx.commandOrOp(cmdIndex);
            
            result = executeCommand(cmd, input);
            currentValue = result;
            stdoutValue = result;

            cmdIndex++;

            if (pipeIndex < ctx.pipeOp().size()) {
                CompShParser.PipeOpContext pipeOp = ctx.pipeOp(pipeIndex);

                if (pipeOp instanceof CompShParser.StdoutPipeContext) {
                    input = result;
                } else if (pipeOp instanceof CompShParser.ExitCodePipeContext) {
                    if (cmdIndex < ctx.commandOrOp().size() && ctx.commandOrOp(cmdIndex) instanceof CompShParser.StoreOpContext) {
                        CompShParser.StoreOpContext storeOp = (CompShParser.StoreOpContext) ctx.commandOrOp(cmdIndex);
                        String varName = storeOp.ID().getText();
                        variableStore.put(varName, String.valueOf(lastExitCode));
                        cmdIndex++;
                    }
                    input = null;
                } else if (pipeOp instanceof CompShParser.StderrPipeContext) {
                    if (cmdIndex < ctx.commandOrOp().size() && ctx.commandOrOp(cmdIndex) instanceof CompShParser.StoreOpContext) {
                        CompShParser.StoreOpContext storeOp = (CompShParser.StoreOpContext) ctx.commandOrOp(cmdIndex);
                        String varName = storeOp.ID().getText();
                        variableStore.put(varName, lastErrorOutput != null ? lastErrorOutput : "");
                        cmdIndex++;
                    }
                    input = null;
                } else if (pipeOp instanceof CompShParser.DirectToStdoutPipeContext) {
                    if (lastExitCode == 0 && stdoutValue != null && !stdoutValue.isEmpty()) {
                        System.out.println(stdoutValue); 
                    }
                    result = null;
                    input = null;
                    currentValue = null;
                }
                pipeIndex++;
            }
        }

        currentValue = savedCurrentValue;
        return result;
    }

    private String executeCommand(CompShParser.CommandOrOpContext cmd, String input) {
        if (cmd instanceof CompShParser.ExecStringCommandContext) {
            CompShParser.ExecStringCommandContext execCmd = (CompShParser.ExecStringCommandContext) cmd;
            String command = execCmd.STRING().getText().replaceAll("\"", "");
            return simulateCommandExecution(command, null, input);
        } else if (cmd instanceof CompShParser.ExecStringCommandWithArgsContext) {
            CompShParser.ExecStringCommandWithArgsContext execCmd = (CompShParser.ExecStringCommandWithArgsContext) cmd;
            String command = execCmd.STRING().getText().replaceAll("\"", "");
            String savedExpression = currentValue;
            String args = visit(execCmd.exprList());
            currentValue = savedExpression;
            return simulateCommandExecution(command, args, input);
        } else if (cmd instanceof CompShParser.ExprCommandContext) {
            String result = visit(((CompShParser.ExprCommandContext) cmd).expr());
            currentValue = result;
            return result;
        } else if (cmd instanceof CompShParser.StdoutOpContext) {
            if (currentValue != null && !currentValue.isEmpty()) {
                System.out.println(currentValue);
            }
            return null;
        } else if (cmd instanceof CompShParser.StderrOpContext) {
            if (currentValue != null && !currentValue.isEmpty()) {
                System.err.println(currentValue); 
            }
            return null;
        } else if (cmd instanceof CompShParser.StoreOpContext) {
            CompShParser.StoreOpContext storeOp = (CompShParser.StoreOpContext) cmd;
            String varName = storeOp.ID().getText();
            String value = currentValue != null ? currentValue : "";
            variableStore.put(varName, value);
            return null;
        } else if (cmd instanceof CompShParser.VarStdoutContext) {
            String varName = ((CompShParser.VarStdoutContext) cmd).ID().getText();
            String value = variableStore.get(varName);
            if (value == null) {
                throw new RuntimeException("Variable '" + varName + "' not defined");
            }
            currentValue = value;
            return value;
        }
        String result = visit(cmd);
        currentValue = result;
        return result;
    }

    @Override
    public String visitPipeChainStmt(CompShParser.PipeChainStmtContext ctx) {
        return visit(ctx.pipeChain());
    }

    @Override
    public String visitStoreOp(CompShParser.StoreOpContext ctx) {
        String varName = ctx.ID().getText();
        String value = currentValue != null ? currentValue : "";
        variableStore.put(varName, value);
        return null;
    }

    @Override
    public String visitStdoutOp(CompShParser.StdoutOpContext ctx) {
        if (currentValue != null && !currentValue.isEmpty()) {
            System.out.println(currentValue); 
        }
        return null;
    }

    @Override
    public String visitStderrOp(CompShParser.StderrOpContext ctx) {
        if (currentValue != null && !currentValue.isEmpty()) {
            System.err.println(currentValue); 
        }
        return null;
    }

    @Override
    public String visitExprCommand(CompShParser.ExprCommandContext ctx) {
        String result = visit(ctx.expr());
        currentValue = result;
        return result;
    }

    @Override
    public String visitStringExpr(CompShParser.StringExprContext ctx) {
        String raw = ctx.STRING().getText().replaceAll("\"", "");
        currentValue = raw;
        return raw;
    }

    @Override
    public String visitNewlineLiteral(CompShParser.NewlineLiteralContext ctx) {
        return "\n";
    }

    @Override
    public String visitIntExpr(CompShParser.IntExprContext ctx) {
        String result = ctx.INT().getText();
        currentValue = result;
        return result;
    }

    @Override
    public String visitRealExpr(CompShParser.RealExprContext ctx) {
        String result = ctx.REAL().getText();
        currentValue = result;
        return result;
    }

    @Override
    public String visitVarExpr(CompShParser.VarExprContext ctx) {
        String varName = ctx.ID().getText();
        String value = variableStore.get(varName);
        if (value == null) {
            throw new RuntimeException("Variable '" + varName + "' not defined");
        }
        currentValue = value;
        return value;
    }

    @Override
    public String visitAddSubExpr(CompShParser.AddSubExprContext ctx) {
        String leftVal = visit(ctx.expr(0));
        String rightVal = visit(ctx.expr(1));
        String op = ctx.getChild(1).getText();

        if (op.equals("+")) {
            try {
                double left = Double.parseDouble(leftVal);
                double right = Double.parseDouble(rightVal);
                currentValue = String.valueOf(left + right);
                return currentValue;
            } catch (NumberFormatException e) {
                String result = leftVal + rightVal;
                currentValue = result;
                return result;
            }
        } else {
            try {
                double left = Double.parseDouble(leftVal);
                double right = Double.parseDouble(rightVal);
                currentValue = String.valueOf(left - right);
                return currentValue;
            } catch (NumberFormatException e) {
                throw new RuntimeException("Cannot perform subtraction on text values.");
            }
        }
    }

    @Override
    public String visitMulDivExpr(CompShParser.MulDivExprContext ctx) {
        String leftVal = visit(ctx.expr(0));
        String rightVal = visit(ctx.expr(1));
        String op = ctx.getChild(1).getText();

        try {
            double left = Double.parseDouble(leftVal);
            double right = Double.parseDouble(rightVal);
            currentValue = op.equals("*") ? String.valueOf(left * right) : String.valueOf(left / right);
            return currentValue;
        } catch (NumberFormatException e) {
            throw new RuntimeException("Cannot perform " + op + " on text values: '" + leftVal + "' " + op + " '" + rightVal + "'");
        }
    }

    @Override
    public String visitParenExpr(CompShParser.ParenExprContext ctx) {
        String result = visit(ctx.expr());
        currentValue = result;
        return result;
    }

    @Override
    public String visitRedirExpr(CompShParser.RedirExprContext ctx) {
        String left = visit(ctx.expr(0));
        String right = visit(ctx.expr(1));
        String result = left + right;
        currentValue = result;
        return result;
    }

    @Override
    public String visitInputStore(CompShParser.InputStoreContext ctx) {
        String prompt = visit(ctx.expr());
        System.out.print(prompt);
        System.out.flush();
        String input = scanner.nextLine();
        String varName = ctx.ID().getText();
        variableStore.put(varName, input);
        currentValue = input;
        return null;
    }

    @Override
    public String visitExecStringCommand(CompShParser.ExecStringCommandContext ctx) {
        String command = ctx.STRING().getText().replaceAll("\"", "");
        String result = simulateCommandExecution(command, null, currentValue);
        currentValue = result;
        return result;
    }

    @Override
    public String visitExecStringCommandWithArgs(CompShParser.ExecStringCommandWithArgsContext ctx) {
        String command = ctx.STRING().getText().replaceAll("\"", "");
        String savedExpression = currentValue;
        String arguments = visit(ctx.exprList());
        currentValue = savedExpression;
        String result = simulateCommandExecution(command, arguments, currentValue);
        currentValue = result;
        return result;
    }

    @Override
    public String visitExecVarCommand(CompShParser.ExecVarCommandContext ctx) {
        String varName = ctx.ID().getText();
        String value = variableStore.get(varName);

        if (value == null) {
            currentValue = null;
            return "[exec failed] Variable '" + varName + "' is undefined or null";
        }

        String result = simulateCommandExecution(value, null, currentValue);
        currentValue = result;
        return result;
    }

    private String simulateCommandExecution(String command, String arguments, String input) {
        if (command == null || command.trim().isEmpty()) {
            lastExitCode = 1;
            lastErrorOutput = "[exec failed] null or empty command";
            return lastErrorOutput;
        }

        if (command.equals("bc") && input != null) {
            try {
                String expression = input.trim();
                double result = evaluateMathExpression(expression);
                lastExitCode = 0;
                lastErrorOutput = "";
                return String.valueOf(result);
            } catch (Exception e) {
                lastExitCode = 1;
                lastErrorOutput = "[calc error] " + e.getMessage();
                return lastErrorOutput;
            }
        }

        try {
            List<String> cmdList = new ArrayList<>();
            cmdList.add(command.trim());
            if (arguments != null && !arguments.trim().isEmpty()) {
                cmdList.addAll(Arrays.asList(arguments.trim().split("\\s+")));
            }

            ProcessBuilder pb = new ProcessBuilder(cmdList);
            Process process = pb.start();

            if (input != null && !input.isEmpty()) {
                try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()))) {
                    writer.write(input);
                    writer.newLine();
                    writer.flush();
                }
            }

            ExecutorService executor = Executors.newFixedThreadPool(2);
            Future<String> stdoutFuture = executor.submit(() -> {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                    StringBuilder output = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        output.append(line).append("\n");
                    }
                    return output.toString(); 
                }
            });
            Future<String> stderrFuture = executor.submit(() -> {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {
                    StringBuilder errorOutput = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        errorOutput.append(line).append("\n");
                    }
                    return errorOutput.toString(); 
                }
            });

            String output = stdoutFuture.get(10, TimeUnit.SECONDS);
            lastErrorOutput = stderrFuture.get(10, TimeUnit.SECONDS);
            lastExitCode = process.waitFor(10, TimeUnit.SECONDS) ? process.exitValue() : 1;

            executor.shutdownNow();
            process.destroy();

            return output; 
        } catch (TimeoutException e) {
            lastExitCode = 1;
            lastErrorOutput = "[exec timeout] " + command;
            return "";
        } catch (Exception e) {
            lastExitCode = 1;
            lastErrorOutput = "[exec failed] " + command + ": " + e.getMessage();
            return "";
        }
    }

    private double evaluateMathExpression(String expression) {
        while (expression.contains("sqrt(")) {
            int start = expression.indexOf("sqrt(");
            int parenCount = 1;
            int end = start + 5;

            while (parenCount > 0 && end < expression.length()) {
                if (expression.charAt(end) == '(') parenCount++;
                if (expression.charAt(end) == ')') parenCount--;
                end++;
            }

            String sqrtContent = expression.substring(start + 5, end - 1);
            double sqrtValue = evaluateMathExpression(sqrtContent);
            double sqrtResult = Math.sqrt(sqrtValue);

            expression = expression.substring(0, start) + sqrtResult + expression.substring(end);
        }

        return evaluateSimpleExpression(expression);
    }

    private double evaluateSimpleExpression(String expr) {
        expr = expr.trim();

        if (expr.startsWith("(") && expr.endsWith(")") && isBalanced(expr)) {
            return evaluateSimpleExpression(expr.substring(1, expr.length() - 1));
        }

        if (expr.startsWith("-") && isNumber(expr.substring(1))) {
            return -Double.parseDouble(expr.substring(1));
        }

        if (isNumber(expr)) {
            return Double.parseDouble(expr);
        }

        int addIndex = findOperatorIndex(expr, '+');
        if (addIndex != -1) {
            double left = evaluateSimpleExpression(expr.substring(0, addIndex));
            double right = evaluateSimpleExpression(expr.substring(addIndex + 1));
            return left + right;
        }

        int subIndex = findOperatorIndex(expr, '-');
        if (subIndex > 0) {
            double left = evaluateSimpleExpression(expr.substring(0, subIndex));
            double right = evaluateSimpleExpression(expr.substring(subIndex + 1));
            return left - right;
        }

        int mulIndex = findOperatorIndex(expr, '*');
        if (mulIndex != -1) {
            double left = evaluateSimpleExpression(expr.substring(0, mulIndex));
            double right = evaluateSimpleExpression(expr.substring(mulIndex + 1));
            return left * right;
        }

        int divIndex = findOperatorIndex(expr, '/');
        if (divIndex != -1) {
            double left = evaluateSimpleExpression(expr.substring(0, divIndex));
            double right = evaluateSimpleExpression(expr.substring(divIndex + 1));
            return left / right;
        }

        throw new RuntimeException("Cannot parse expression: " + expr);
    }

    private boolean isBalanced(String expr) {
        int count = 0;
        for (int i = 1; i < expr.length() - 1; i++) {
            if (expr.charAt(i) == '(') count++;
            if (expr.charAt(i) == ')') count--;
            if (count < 0) return false;
        }
        return count == 0;
    }

    private boolean isNumber(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private int findOperatorIndex(String expr, char op) {
        int parenLevel = 0;
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == ')') parenLevel++;
            if (c == '(') parenLevel--;
            if (c == op && parenLevel == 0) {
                if (op == '-' && i == 0) continue;
                if (op == '-' && i > 0 && "+-*/(".indexOf(expr.charAt(i-1)) != -1) continue;
                return i;
            }
        }
        return -1;
    }

    @Override
    public String visitVarDecl(CompShParser.VarDeclContext ctx) {
        String type = ctx.TYPE().getText();
        CompShParser.IdListContext idList = ctx.idList();

        for (int i = 0; i < idList.ID().size(); i++) {
            String varName = idList.ID(i).getText();
            switch (type) {
                case "text":
                    variableStore.put(varName, "");
                    break;
                case "integer":
                    variableStore.put(varName, "0");
                    break;
                case "real":
                    variableStore.put(varName, "0.0");
                    break;
                case "program":
                    variableStore.put(varName, "");
                    break;
            }
        }
        return null;
    }

    @Override
    public String visitConcatExprLeft(CompShParser.ConcatExprLeftContext ctx) {
        String left = ctx.STRING().getText().replaceAll("\"", "");
        String right = visit(ctx.expr());

        String result = left + right;
        currentValue = result;
        return result;
    }

    @Override
    public String visitConcatExprRight(CompShParser.ConcatExprRightContext ctx) {
        String left = visit(ctx.expr());
        String right = ctx.STRING().getText().replaceAll("\"", "");

        String result = left + right;
        currentValue = result;
        return result;
    }

    @Override
    public String visitAtomExpr(CompShParser.AtomExprContext ctx) {
        String result = visit(ctx.atom());
        currentValue = result;
        return result;
    }

    @Override
    public String visitVarStdout(CompShParser.VarStdoutContext ctx) {
        String varName = ctx.ID().getText();
        String value = variableStore.get(varName);
        if (value == null) {
            throw new RuntimeException("Variable '" + varName + "' not defined");
        }
        currentValue = value;
        return value;
    }

    @Override
    public String visitTypeCastExpr(CompShParser.TypeCastExprContext ctx) {
        String targetType = ctx.TYPE().getText();
        String value = visit(ctx.expr());

        try {
            switch (targetType) {
                case "text":
                    currentValue = value;
                    return value;
                case "integer":
                    String cleanValue = value.replace("\"", "");
                    int intVal = (int) Double.parseDouble(cleanValue);
                    currentValue = String.valueOf(intVal);
                    return currentValue;
                case "real":
                    String cleanValueReal = value.replace("\"", "");
                    double realVal = Double.parseDouble(cleanValueReal);
                    currentValue = String.valueOf(realVal);
                    return currentValue;
                default:
                    throw new RuntimeException("Unsupported conversion to " + targetType);
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("Cannot convert '" + value + "' to " + targetType);
        }
    }

    @Override
    public String visitIfStmt(CompShParser.IfStmtContext ctx) {
        String boolResult = visit(ctx.boolExpr());
        boolean condition = Boolean.parseBoolean(boolResult);

        if (condition) {
            if (ctx.stat().size() > 0) {
                visit(ctx.stat(0));
            }
        } else {
            for (int i = 1; i < ctx.stat().size(); i++) {
                visit(ctx.stat(i));
            }
        }
        return null;
    }

    @Override
    public String visitCompExpr(CompShParser.CompExprContext ctx) {
        String leftVal = visit(ctx.expr(0));
        String rightVal = visit(ctx.expr(1));
        String operator = ctx.relOp().getText();

        if (isNumber(leftVal) && isNumber(rightVal)) {
            double left = Double.parseDouble(leftVal);
            double right = Double.parseDouble(rightVal);

            boolean result = switch (operator) {
                case "<" -> left < right;
                case ">" -> left > right;
                case "=" -> left == right;
                case "/=" -> left != right;
                default -> false;
            };

            currentValue = String.valueOf(result);
            return currentValue;
        }

        boolean result = switch (operator) {
            case "=" -> leftVal.equals(rightVal);
            case "/=" -> !leftVal.equals(rightVal);
            default -> throw new RuntimeException("Cannot use operator '" + operator + "' on non-numeric values");
        };

        currentValue = String.valueOf(result);
        return currentValue;
    }

    @Override
    public String visitListExpr(CompShParser.ListExprContext ctx) {
        StringBuilder args = new StringBuilder();
        if (ctx.exprList() != null) {
            String listResult = visit(ctx.exprList());
            if (listResult != null) {
                args.append(listResult);
            }
        }
        return args.toString().trim();
    }

    @Override
    public String visitListElement(CompShParser.ListElementContext ctx) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < ctx.expr().size(); i++) {
            String arg = visit(ctx.expr(i));
            if (i > 0) {
                result.append(" ");
            }
            result.append(arg.replace("\"", ""));
        }
        return result.toString();
    }
}
