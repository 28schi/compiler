package parser;

import scanner.*;
import ast.*;

import java.util.*;


/**
 * Parser.java is a top down, recursive descent parser witout backtracking. 
 * 
 * @author Serena Chi
 * @version 3/6/26
 */
public class Parser
{
    scanner.Scanner scanner;
    String currToken;
    
    /**
     * Constructs a parser with an inputted scanner.
     * 
     * @param s the scanner the parser will use
     * @throws ScanErrorException exception scanner throws
     */
    public Parser(scanner.Scanner s) throws ScanErrorException
    {
        scanner = s;
        currToken = scanner.nextToken();
    }

    /**
     * Checks if the current token matches an expected token. If yes, eats the token.
     * If no, throws an error.
     * @param exp the expected token
     * @throws ScanErrorException exception scanner throws
     */
    public void eat(String exp) throws ScanErrorException
    {
        if (currToken.equals(exp))
        {
            currToken = scanner.nextToken();
        }
        else
        {
            throw (new IllegalArgumentException("Expected: "+exp+", but found: "+currToken));
        }
    }

    /**
     * Given that the current token is an integer, return the integer and eat
     * the current token.
     * 
     * precondition: current token is an integer
     * postcondition: number token has been eaten
     * @return the value of the parsed integer
     * @throws ScanErrorException exception scanner throws
     */
    private Expression parseNumber() throws ScanErrorException
    {
        Expression num = new ast.Number(Integer.parseInt(currToken));
        eat(currToken);
        return num;
    }

    /**
     * Follows the production: 
     * program --> PROCEDURE id ( maybeparms ) ; stmt program | stmt .
     * 
     * @return a program object representing the entire code in the file
     * @throws ScanErrorException error scanner throws when tokens don't align
     */
    public Program parseProgram() throws ScanErrorException
    {
        ArrayList<String> global = new ArrayList<String>();
        ArrayList<ProcedureDeclaration> prds = new ArrayList<ProcedureDeclaration>();
        while (currToken.equals("VAR"))
        {
            eat("VAR");
            global.add(currToken);
            eat(currToken);
            while (currToken.equals(","))
            {
                eat(",");
                global.add(currToken);
                eat(currToken);
            }
            eat(";");
        }
        while (currToken.equals("PROCEDURE"))
        {
            eat("PROCEDURE");
            String idname = currToken;
            eat(currToken);
            eat("(");
            List<String> ps = new ArrayList<String>();
            while (!currToken.equals(")"))
            {
                ps.add(currToken);
                eat(currToken);
                if (currToken.equals(","))
                {
                    eat(",");
                }
                else
                {
                    break;
                }
            }
            eat(")");
            eat(";");
            List<String> localVars = new ArrayList<String>();
            while (currToken.equals("VAR"))
            {
                eat("VAR");
                localVars.add(currToken);
                eat(currToken);
                while (currToken.equals(","))
                {
                    eat(",");
                    localVars.add(currToken);
                    eat(currToken);
                }
                eat(";");
            }
            Statement action = parseStatement();
            prds.add(new ProcedureDeclaration(idname, ps, localVars, action));
        }
        Statement main = parseStatement();
        return new Program(main, prds, global);
    }

    /**
     * Follows the production: 
     * stmt --> WRITELN(expr) ; | BEGIN whilebegin;
     * whilebegin --> END ; | stmt whilebegin;
     * 
     * @return statement to be executed
     * @throws ScanErrorException exception scanner throws, expected token was not what was found
     */
    public Statement parseStatement() throws ScanErrorException
    {
        if (currToken.equals("WRITELN"))
        {
            eat("WRITELN");
            eat("(");
            Expression e = parseExpr();
            eat(")");
            eat(";");
            return new Writeln(e);
        }
        else if (currToken.equals("BEGIN"))
        {
            List<Statement> arr = new ArrayList<Statement>();
            eat("BEGIN");
            while (!currToken.equals("END"))
            {
                arr.add(parseStatement());
            }
            eat("END");
            eat(";");
            return new Block(arr);
        }
        else if (currToken.equals("IF"))
        {
            eat("IF");
            Condition c = parseCond();
            if (currToken.equals("THEN"))
            {
                eat("THEN");
            }
            Statement s = parseStatement();
            return new If(c, s);
        }
        else if (currToken.equals("WHILE"))
        {
            eat("WHILE");
            Condition c = parseCond();
            eat("DO");
            Statement s = parseStatement();
            return new While(c, s);
        }
        else if (currToken.equals("REPEAT"))
        {
            eat("REPEAT");
            Statement s = parseStatement();
            eat("UNTIL");
            Condition c = parseCond();
            eat(";");
            return new RepeatUntil(c, s);
        }
        else if (currToken.equals("READLN"))
        {
            eat("READLN");
            eat("(");
            String v = currToken;
            eat(currToken);
            eat(")");
            eat(";");
            return new Readln(v);
        }
        else if (currToken.equals("FOR"))
        {
            eat("FOR");
            String n = currToken;
            eat(currToken);
            eat(":=");
            Expression start = parseExpr();
            Assignment s = new Assignment(n, start);
            eat("TO");
            Expression end = parseExpr();
            eat("DO");
            Statement task = parseStatement();
            return new For(s, end, task);
        }
        else
        {
            String n = currToken;
            eat(currToken);
            eat(":=");
            Expression e = parseExpr();
            eat(";");
            return new Assignment(n, e);
        }
    }

    /**
     * Follows the production: factor --> ( expr ) | - factor | num
     * 
     * @return the resulting number after evaluating the math
     * @throws ScanErrorException exception scanner throws
     */
    private Expression parseFactor() throws ScanErrorException
    {
        if (currToken.equals("("))
        {
            eat("(");
            Expression res = parseExpr();
            eat(")");
            return res;
        }
        else if (currToken.equals("-"))
        {
            eat("-");
            return new BinOp(new ast.Number(0), parseFactor(), "-");
        }
        try 
        {
            return parseNumber();
        }
        catch (NumberFormatException e)
        {
            String name = currToken;
            eat(currToken);
            if (currToken.equals("("))
            {
                eat("(");
                List<Expression> vals = new ArrayList<Expression>();
                while (!currToken.equals(")"))
                {
                    vals.add(parseExpr());
                    if (currToken.equals(","))
                    {
                        eat(",");
                    }
                    else
                    {
                        break;
                    }
                }
                eat(")");
                return new ProcedureCall(name, vals);
            }
            return new Variable(name);
        }
    }

    /**
     * Follows the production: 
     * term --> factor whileterm
     * whileterm --> * factor whileterm | / factor whileterm | ε
     * 
     * @return the resulting number after evaluating the math
     * @throws ScanErrorException exception scanner throws
     */
    private Expression parseTerm() throws ScanErrorException
    {
        Expression res = parseFactor();  
        while (currToken.equals("*") || currToken.equals("/") )  
        {     
            if (currToken.equals("*"))            
            {                
                eat("*");                
                res = new BinOp(res, parseFactor(), "*");
            }            
            else if (currToken.equals("/"))            
            {                
                eat("/");                
                res = new BinOp(res, parseFactor(), "/");
            }    
        } 
        return res; 
    }

    /**
     * Follows the production:
     * expr --> term whileexpr
     * whileexpr --> + whileexper | - whilexpr | ε
     * 
     * @return the resulting number after evaluating the mathematical expression
     * @throws ScanErrorException exception scanner throws
     */
    private Expression parseExpr() throws ScanErrorException
    {
        Expression res = parseTerm();
        while (currToken.equals("+")|| currToken.equals("-"))
        {
            if (currToken.equals("+"))            
            {                
                eat("+");                
                res = new BinOp(res, parseTerm(), "+");
            }            
            else if (currToken.equals("-"))            
            {                
                eat("-");                
                res = new BinOp(res, parseTerm(), "-");
            }    
        }
        return res;
    }

    /**
     * Parses the following production:
     * cond --> expr relop expr
     * 
     * @return parsed condition for if conditional.
     * @throws ScanErrorException exception scanner throws
     */
    private Condition parseCond() throws ScanErrorException
    {
        if (currToken.equals("("))
        {
            eat("(");
            Expression e1 = parseExpr();
            String relop = parseRelop();
            Expression e2 = parseExpr();
            eat(")");
            return new Condition(e1, relop, e2);
        }
        else
        {
            Expression e1 = parseExpr();
            String relop = parseRelop();
            Expression e2 = parseExpr();
            return new Condition(e1, relop, e2);
        }
    }

    /**
     * Returns the relop.
     * 
     * @return relop
     * @throws ScanErrorException exception scanner throws
     */
    private String parseRelop() throws ScanErrorException
    {
        String res;
        if (currToken.equals("="))
        {
            eat("=");
            res = "=";
        }
        else if (currToken.equals("<"))
        {
            eat("<");
            res = "<";
        }
        else if (currToken.equals(">"))
        {
            eat(">");
            res = ">";
        }
        else if (currToken.equals(">="))
        {
            eat(">=");
            res = ">=";
        }
        else if (currToken.equals("<="))
        {
            eat("<=");
            res = "<=";
        }
        else
        {
            eat("<>");
            res = "<>";
        }
        return res;
    }

}

