grammar CompSh;

prog: (stat NEWLINE?)* EOF;

stat
  : pipeChain (';')?                                         # PipeChainStmt
  | 'stdin' expr PIPE 'store' 'in' ID (':' TYPE)? (';')?     # InputStore
  | 'stdin' PIPE 'store' ('in')? ID (':' TYPE)? (';')?       # InputStoreNoExpr
  | idList ':' TYPE (';')?                                    # VarDecl
  | 'if' boolExpr 'then' stat* ('else' stat*)? 'end'         # IfStmt
  | 'loop' 'while' boolExpr 'do' stat* 'until' boolExpr 'end' # LoopWhileUntilStmt
  | 'loop' stat* 'while' boolExpr 'do' stat* 'end'           # LoopMiddleStmt
  | 'loop' 'while' boolExpr 'do' stat* 'end'                 # LoopWhileStmt
  | 'loop' stat* 'until' boolExpr 'end'                      # LoopUntilStmt
  | 'loop' stat* 'end'                                       # LoopStmt
  ;

idList: ID (',' ID)* ;


pipeChain
  : commandOrOp (pipeOp commandOrOp)* (';')? 
  ;

pipeOp
  : '|'   # StdoutPipe
  | '|&'  # StderrPipe
  | '|?'  # ExitCodePipe
  | '||'  # DirectToStdoutPipe
  ;

commandOrOp
  : '!' STRING '!' '[' exprList ']'   # ExecStringCommandWithArgs
  | '!' STRING '!'                    # ExecStringCommand
  | '!' ID '!' '[' exprList ']'       # ExecVarCommandWithArgs
  | '!' ID '!'                        # ExecVarCommand
  | expr                              # ExprCommand
  | 'stdout'                          # StdoutOp
  | 'stderr'                          # StderrOp
  | 'store' ('in')? ID (':' TYPE)? (';')? # StoreOp
  | ID                                # VarStdout
  | ID '&' 'stdout'                   # VarStderrToStdout
  | ID '?' 'stdout'                   # VarExitCodeToStdout
  | ID '$' 'stdout'                   # VarExprToStdout
  | '/' expr                          # GrepCommand
  | 'prefix' expr                     # PrefixCommand
  | 'suffix' expr                     # SuffixCommand
  | expr '^' expr                     # RedirExpr
  ;

expr
  : expr (MUL | DIV) expr             # MulDivExpr
  | expr (PLUS | MINUS) expr          # AddSubExpr
  | STRING '+' expr                   # ConcatExprLeft  
  | expr '+' STRING                   # ConcatExprRight 
  | atom                              # AtomExpr
  ;

exprList
  : expr (',' expr)*                  # ListElement
  ;

atom
  : LPAREN expr RPAREN                # ParenExpr
  | TYPE LPAREN expr RPAREN           # TypeCastExpr
  | STRING                            # StringExpr
  | INT                               # IntExpr
  | REAL                              # RealExpr
  | ID                                # VarExpr
  | NEWLINE_LITERAL                   # NewlineLiteral
  | '[' exprList ']'                  # ListExpr
  ;



boolExpr
  : boolExpr 'or' boolExpr            # OrExpr
  | boolExpr 'and' boolExpr          # AndExpr
  | 'not' boolExpr                   # NotExpr
  | expr relOp expr                  # CompExpr
  | 'true'                           # TrueLiteral
  | 'false'                          # FalseLiteral
  | '(' boolExpr ')'                # ParenBoolExpr
  ;

relOp
  : '='
  | '/='
  | '<'
  | '<='
  | '>'
  | '>='
  ;

PIPE: '|';
AMP: '&';
QMARK: '?';
DOLLAR: '$';

NEWLINE_LITERAL: 'NL';
TYPE: 'text' | 'integer' | 'real' | 'program' | 'list';

STDIN: 'stdin';
STDOUT: 'stdout';
STDERR: 'stderr';
STORE: 'store';
IN: 'in';

PLUS: '+';
MINUS: '-';
MUL: '*';
DIV: '/';
LPAREN: '(';
RPAREN: ')';

EQ: '=';
NEQ: '/=';
LT: '<';
LE: '<=';
GT: '>';
GE: '>=';

AND: 'and';
OR: 'or';
NOT: 'not';
TRUE: 'true';
FALSE: 'false';

REAL: [0-9]+ '.' [0-9]+;
INT: [0-9]+;
STRING: '"' (~["\r\n])* '"';
ID: [a-zA-Z_][a-zA-Z0-9_]*;

NEWLINE: '\r'? '\n' -> skip;
WS: [ \t]+ -> skip;
COMMENT: '#' ~[\r\n]* -> skip;