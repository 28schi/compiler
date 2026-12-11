package ast;

import environment.*;

/**
 * Represents a while loop.
 * 
 * @author Serena
 * @version 4/6/26
 */
public class While extends Statement
{
    private Condition cond;
    private Statement stmt;

    /**
     * Constructs a new while object with a condition and an action.
     * 
     * @param c the conditional
     * @param t the do statement
     */
    public While(Condition c, Statement t)
    {
        cond = c;
        stmt = t;
    }

    /**
     * Executes the statement while the condition is true.
     * 
     * @param e environment where execution takes place
     */
    public void exec(Environment e)
    {
        while (cond.eval(e))
        {
            stmt.exec(e);
        }
    }

    /**
     * Writes MIPS instructions for a while loop
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        int id = e.getID()+1;
        e.emit("while"+id+":");
        cond.compile(e);
        stmt.compile(e);
        e.emit("j while"+id+"     # continues while loop");
        e.emit("endif"+id+":");
    }
}
