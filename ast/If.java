package ast;

import environment.*;

/**
 * Represents an if conditional.
 * 
 * @author Serena Chi
 * @version 4/6/26
 */
public class If extends Statement
{
    private Condition cond;
    private Statement then;

    /**
     * Constructs an if object with a condition and a then-statement.
     * 
     * @param c conditional
     * @param t then statement
     */
    public If(Condition c, Statement t)
    {
        cond = c;
        then = t;
    }

    /**
     * Executes the statement if the conditional is true.
     * 
     * @param e the environment in which execution takes place.
     */
    public void exec(Environment e)
    {
        if (cond.eval(e))
        {
            then.exec(e);
        }
    }

    /**
     * Writes MIPS instructions for a conditional
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        cond.compile(e);
        int id = e.getID();
        then.compile(e);
        e.emit("endif"+id+":");
    }
}
