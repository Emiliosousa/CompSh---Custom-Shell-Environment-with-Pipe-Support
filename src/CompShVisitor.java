// Generated from CompSh.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CompShParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CompShVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CompShParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(CompShParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PipeChainStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPipeChainStmt(CompShParser.PipeChainStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InputStore}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputStore(CompShParser.InputStoreContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InputStoreNoExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputStoreNoExpr(CompShParser.InputStoreNoExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarDecl}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(CompShParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(CompShParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopWhileUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopWhileUntilStmt(CompShParser.LoopWhileUntilStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopMiddleStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopMiddleStmt(CompShParser.LoopMiddleStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopWhileStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopWhileStmt(CompShParser.LoopWhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopUntilStmt(CompShParser.LoopUntilStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LoopStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoopStmt(CompShParser.LoopStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CompShParser#idList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdList(CompShParser.IdListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CompShParser#pipeChain}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPipeChain(CompShParser.PipeChainContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStdoutPipe(CompShParser.StdoutPipeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StderrPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStderrPipe(CompShParser.StderrPipeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExitCodePipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExitCodePipe(CompShParser.ExitCodePipeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DirectToStdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDirectToStdoutPipe(CompShParser.DirectToStdoutPipeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecStringCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecStringCommandWithArgs(CompShParser.ExecStringCommandWithArgsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecStringCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecStringCommand(CompShParser.ExecStringCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecVarCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecVarCommandWithArgs(CompShParser.ExecVarCommandWithArgsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExecVarCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExecVarCommand(CompShParser.ExecVarCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprCommand(CompShParser.ExprCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StdoutOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStdoutOp(CompShParser.StdoutOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StderrOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStderrOp(CompShParser.StderrOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StoreOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStoreOp(CompShParser.StoreOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarStdout(CompShParser.VarStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarStderrToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarStderrToStdout(CompShParser.VarStderrToStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarExitCodeToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExitCodeToStdout(CompShParser.VarExitCodeToStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarExprToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExprToStdout(CompShParser.VarExprToStdoutContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GrepCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGrepCommand(CompShParser.GrepCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrefixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrefixCommand(CompShParser.PrefixCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SuffixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSuffixCommand(CompShParser.SuffixCommandContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RedirExpr}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRedirExpr(CompShParser.RedirExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulDivExpr(CompShParser.MulDivExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtomExpr(CompShParser.AtomExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubExpr(CompShParser.AddSubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConcatExprLeft}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConcatExprLeft(CompShParser.ConcatExprLeftContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConcatExprRight}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConcatExprRight(CompShParser.ConcatExprRightContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListElement}
	 * labeled alternative in {@link CompShParser#exprList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListElement(CompShParser.ListElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenExpr(CompShParser.ParenExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeCastExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeCastExpr(CompShParser.TypeCastExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringExpr(CompShParser.StringExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntExpr(CompShParser.IntExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RealExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRealExpr(CompShParser.RealExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarExpr(CompShParser.VarExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewlineLiteral}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewlineLiteral(CompShParser.NewlineLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListExpr(CompShParser.ListExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpr(CompShParser.AndExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParenBoolExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParenBoolExpr(CompShParser.ParenBoolExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TrueLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTrueLiteral(CompShParser.TrueLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompExpr(CompShParser.CompExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NotExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotExpr(CompShParser.NotExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpr(CompShParser.OrExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FalseLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFalseLiteral(CompShParser.FalseLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link CompShParser#relOp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelOp(CompShParser.RelOpContext ctx);
}