// Generated from CompSh.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CompShParser}.
 */
public interface CompShListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CompShParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(CompShParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(CompShParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PipeChainStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterPipeChainStmt(CompShParser.PipeChainStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PipeChainStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitPipeChainStmt(CompShParser.PipeChainStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InputStore}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterInputStore(CompShParser.InputStoreContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InputStore}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitInputStore(CompShParser.InputStoreContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InputStoreNoExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterInputStoreNoExpr(CompShParser.InputStoreNoExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InputStoreNoExpr}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitInputStoreNoExpr(CompShParser.InputStoreNoExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarDecl}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(CompShParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarDecl}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(CompShParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(CompShParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(CompShParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopWhileUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterLoopWhileUntilStmt(CompShParser.LoopWhileUntilStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopWhileUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitLoopWhileUntilStmt(CompShParser.LoopWhileUntilStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopMiddleStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterLoopMiddleStmt(CompShParser.LoopMiddleStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopMiddleStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitLoopMiddleStmt(CompShParser.LoopMiddleStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopWhileStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterLoopWhileStmt(CompShParser.LoopWhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopWhileStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitLoopWhileStmt(CompShParser.LoopWhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterLoopUntilStmt(CompShParser.LoopUntilStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopUntilStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitLoopUntilStmt(CompShParser.LoopUntilStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LoopStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void enterLoopStmt(CompShParser.LoopStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LoopStmt}
	 * labeled alternative in {@link CompShParser#stat}.
	 * @param ctx the parse tree
	 */
	void exitLoopStmt(CompShParser.LoopStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CompShParser#idList}.
	 * @param ctx the parse tree
	 */
	void enterIdList(CompShParser.IdListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#idList}.
	 * @param ctx the parse tree
	 */
	void exitIdList(CompShParser.IdListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CompShParser#pipeChain}.
	 * @param ctx the parse tree
	 */
	void enterPipeChain(CompShParser.PipeChainContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#pipeChain}.
	 * @param ctx the parse tree
	 */
	void exitPipeChain(CompShParser.PipeChainContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void enterStdoutPipe(CompShParser.StdoutPipeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void exitStdoutPipe(CompShParser.StdoutPipeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StderrPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void enterStderrPipe(CompShParser.StderrPipeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StderrPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void exitStderrPipe(CompShParser.StderrPipeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExitCodePipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void enterExitCodePipe(CompShParser.ExitCodePipeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExitCodePipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void exitExitCodePipe(CompShParser.ExitCodePipeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DirectToStdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void enterDirectToStdoutPipe(CompShParser.DirectToStdoutPipeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DirectToStdoutPipe}
	 * labeled alternative in {@link CompShParser#pipeOp}.
	 * @param ctx the parse tree
	 */
	void exitDirectToStdoutPipe(CompShParser.DirectToStdoutPipeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecStringCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterExecStringCommandWithArgs(CompShParser.ExecStringCommandWithArgsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecStringCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitExecStringCommandWithArgs(CompShParser.ExecStringCommandWithArgsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecStringCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterExecStringCommand(CompShParser.ExecStringCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecStringCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitExecStringCommand(CompShParser.ExecStringCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecVarCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterExecVarCommandWithArgs(CompShParser.ExecVarCommandWithArgsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecVarCommandWithArgs}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitExecVarCommandWithArgs(CompShParser.ExecVarCommandWithArgsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExecVarCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterExecVarCommand(CompShParser.ExecVarCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExecVarCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitExecVarCommand(CompShParser.ExecVarCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterExprCommand(CompShParser.ExprCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitExprCommand(CompShParser.ExprCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StdoutOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterStdoutOp(CompShParser.StdoutOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StdoutOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitStdoutOp(CompShParser.StdoutOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StderrOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterStderrOp(CompShParser.StderrOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StderrOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitStderrOp(CompShParser.StderrOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StoreOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterStoreOp(CompShParser.StoreOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StoreOp}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitStoreOp(CompShParser.StoreOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterVarStdout(CompShParser.VarStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitVarStdout(CompShParser.VarStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarStderrToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterVarStderrToStdout(CompShParser.VarStderrToStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarStderrToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitVarStderrToStdout(CompShParser.VarStderrToStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarExitCodeToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterVarExitCodeToStdout(CompShParser.VarExitCodeToStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarExitCodeToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitVarExitCodeToStdout(CompShParser.VarExitCodeToStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarExprToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterVarExprToStdout(CompShParser.VarExprToStdoutContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarExprToStdout}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitVarExprToStdout(CompShParser.VarExprToStdoutContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GrepCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterGrepCommand(CompShParser.GrepCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GrepCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitGrepCommand(CompShParser.GrepCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrefixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterPrefixCommand(CompShParser.PrefixCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrefixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitPrefixCommand(CompShParser.PrefixCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SuffixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterSuffixCommand(CompShParser.SuffixCommandContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SuffixCommand}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitSuffixCommand(CompShParser.SuffixCommandContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RedirExpr}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void enterRedirExpr(CompShParser.RedirExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RedirExpr}
	 * labeled alternative in {@link CompShParser#commandOrOp}.
	 * @param ctx the parse tree
	 */
	void exitRedirExpr(CompShParser.RedirExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDivExpr(CompShParser.MulDivExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDivExpr(CompShParser.MulDivExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAtomExpr(CompShParser.AtomExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AtomExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAtomExpr(CompShParser.AtomExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSubExpr(CompShParser.AddSubExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSubExpr(CompShParser.AddSubExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConcatExprLeft}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterConcatExprLeft(CompShParser.ConcatExprLeftContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConcatExprLeft}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitConcatExprLeft(CompShParser.ConcatExprLeftContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConcatExprRight}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterConcatExprRight(CompShParser.ConcatExprRightContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConcatExprRight}
	 * labeled alternative in {@link CompShParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitConcatExprRight(CompShParser.ConcatExprRightContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListElement}
	 * labeled alternative in {@link CompShParser#exprList}.
	 * @param ctx the parse tree
	 */
	void enterListElement(CompShParser.ListElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListElement}
	 * labeled alternative in {@link CompShParser#exprList}.
	 * @param ctx the parse tree
	 */
	void exitListElement(CompShParser.ListElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(CompShParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(CompShParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeCastExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterTypeCastExpr(CompShParser.TypeCastExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeCastExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitTypeCastExpr(CompShParser.TypeCastExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterStringExpr(CompShParser.StringExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitStringExpr(CompShParser.StringExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterIntExpr(CompShParser.IntExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitIntExpr(CompShParser.IntExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RealExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterRealExpr(CompShParser.RealExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RealExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitRealExpr(CompShParser.RealExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterVarExpr(CompShParser.VarExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitVarExpr(CompShParser.VarExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewlineLiteral}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterNewlineLiteral(CompShParser.NewlineLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewlineLiteral}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitNewlineLiteral(CompShParser.NewlineLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterListExpr(CompShParser.ListExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListExpr}
	 * labeled alternative in {@link CompShParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitListExpr(CompShParser.ListExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterAndExpr(CompShParser.AndExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AndExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitAndExpr(CompShParser.AndExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParenBoolExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterParenBoolExpr(CompShParser.ParenBoolExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParenBoolExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitParenBoolExpr(CompShParser.ParenBoolExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TrueLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterTrueLiteral(CompShParser.TrueLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TrueLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitTrueLiteral(CompShParser.TrueLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterCompExpr(CompShParser.CompExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitCompExpr(CompShParser.CompExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NotExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterNotExpr(CompShParser.NotExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NotExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitNotExpr(CompShParser.NotExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterOrExpr(CompShParser.OrExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrExpr}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitOrExpr(CompShParser.OrExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FalseLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void enterFalseLiteral(CompShParser.FalseLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FalseLiteral}
	 * labeled alternative in {@link CompShParser#boolExpr}.
	 * @param ctx the parse tree
	 */
	void exitFalseLiteral(CompShParser.FalseLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link CompShParser#relOp}.
	 * @param ctx the parse tree
	 */
	void enterRelOp(CompShParser.RelOpContext ctx);
	/**
	 * Exit a parse tree produced by {@link CompShParser#relOp}.
	 * @param ctx the parse tree
	 */
	void exitRelOp(CompShParser.RelOpContext ctx);
}