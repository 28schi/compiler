package ast;

import environment.*;

/**
 * Represents an assignment to a variable.
 * 
 * @author Serena
 * @version 3/23
 */
public class Assignment extends Statement 
{
    private String var;
    private Expression exp;

    /**
     * Constructor for Assignment Class. Saves an expression and a variable name 
     * to instance variables.
     * @param v name of the new variable
     * @param e expression corresponding to variable
     */
    public Assignment(String v, Expression e)
    {
        var = v;
        exp = e;
    }

    /**
     * Assigns the expres
     * 
     * @param e environment where execution takes place
     */
    public void exec(Environment e)
    {
        e.setVariable(var, exp.eval(e));
    }

    /**
     * Returns the name of the variable
     * 
     * @return var
     */
    public String getName()
    {
        return var;
    }

    /**
     * Writes MIPS instructions for assigning a value to a variable in memory.
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        exp.compile(e);
        if (e.isLocalVariable(var))
        {
            e.emit("sw $v0 " + e.getOffset(var) + "($sp)     # write to local var " + var);
        }
        else
        {
            e.emit("sw $v0 var" + var + "         # writes to memory");
        }
    }
}
