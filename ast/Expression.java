package ast;

import environment.Environment;

/**
 * Abstract class for all expressions, which includes variables, binary operations, and numbers.
 * 
 * @author Serena
 * @version 3/23
 */
public abstract class Expression 
{
    /**
     * Evaluate the expression to find its numerical value.
     * 
     * @param env where expression will be evaluated
     * @return the value of the expression
     */
    public abstract int eval(Environment env);

    /**
     * Writes lines of code to a MIPS file that can be assembled and run later.
     * 
     * @param e the emitter
     */
    public void compile(Emitter e)
    {
        throw new RuntimeException("Implement me!!!!!");
    }
}
