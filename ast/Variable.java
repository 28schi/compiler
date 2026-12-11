package ast;

import environment.*;


/**
 * Represents a variable being called in an expression.
 * 
 * @author Serena
 * @version 3/23
 */
public class Variable extends Expression 
{
    private String name;

    /**
     * Constructor for Variable Class. Saves name of variable to instance variable.
     * @param s name of variable
     */
    public Variable(String s)
    {
        name = s;
    }

    /**
     * Returns the value associated with the variable object.
     * 
     * @param e environment in which evaluation takes place
     * @return value of variable
     */
    public int eval(Environment e)
    {
        return e.getVariable(name);
    }

    /**
     * Writes MIPS instructions for calling a variable in memory.
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        if (e.isLocalVariable(name))
        {
            e.emit("lw $v0 " + e.getOffset(name) + "($sp)     # load local var " + name);
        }
        else
        {
            e.emit("lw $v0 var" + name + "     # loads variable from memory");
        }
    }
}

