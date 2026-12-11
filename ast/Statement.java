package ast;

import environment.Environment;

/**
 * Abstract class for all statements, which includes writelns, assignments, and blocks.
 * 
 * @author Serena
 * @version 3/23
 */
public abstract class Statement
{
    /**
     * Executes the expression to find its numerical value.
     * 
     * @param env where expression will be evaluated
     */
    public abstract void exec(Environment env);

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