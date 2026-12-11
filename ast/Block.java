package ast;

import java.util.List;
import environment.*;


/**
 * Represents a block of statements that begins with BEGIN and ends with END;
 * 
 * @author Serena
 * @version 3/27/26
 */
public class Block extends Statement
{
    private List<Statement> stmts;

    /**
     * Constructor for Block Class. Saves list of statements within a block of code.
     * @param s list of statements within block
     */
    public Block(List<Statement> s)
    {
        stmts = s;
    }

    /**
     * Executes all statements in the block
     * 
     * @param e environment where execution takes place
     */
    public void exec(Environment e)
    {
        for (int i=0; i<stmts.size(); i++)
        {
            stmts.get(i).exec(e);
        }
    }

    /**
     * Writes MIPS instructions for a block in PASCAL
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        for (int i=0; i<stmts.size(); i++)
        {
            stmts.get(i).compile(e);
        }
    }
}
