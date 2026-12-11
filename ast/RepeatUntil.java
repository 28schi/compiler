package ast;

import environment.*;

/**
 * Represents a repeat...until loop.
 * 
 * @author Serena
 * @version 4/6/26
 */
public class RepeatUntil extends Statement
{
    private Condition cond;
    private Statement stmt;

    /**
     * Constructs a new while object with a condition and an action.
     * 
     * @param c the conditional
     * @param t the do statement
     */
    public RepeatUntil(Condition c, Statement t)
    {
        cond = c;
        stmt = t;
    }

    /**
     * Repeats the statement until condition is true.
     * 
     * @param e environment where execution takes place
     */
    public void exec(Environment e)
    {
        do
        {
            stmt.exec(e);
        }
        while (!cond.eval(e));
    }

    /**
     * Writes MIPS instructions for a repeatuntil loop
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        e.emit("repeat"+e.nextLabelID()+":");
        int id = e.getID();
        stmt.compile(e);
        cond.compile(e);
        e.emit("j endrepeat"+id+"     # exits loop bc condition is true");
        e.emit("endif"+e.getID()+":");
        e.emit("j repeat"+id +"     # continues loop bc condition is false");
        e.emit("endrepeat"+id+":");
    }
}
