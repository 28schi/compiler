package ast;

import environment.*;


/**
 * Represents a WRITELN statement.
 * 
 * @author Serena
 * @version 3/23
 */
public class Writeln extends Statement
{
    private Expression exp;

    /**
     * Constructor for Writeln Class. Saves inputted expression to instance variable.
     * 
     * @param e writeln statement found in file
     */
    public Writeln(Expression e)
    {
        exp = e;
    }

    /**
     * Prints the expression in the original Writeln statement.
     * 
     * @param e environment in which execution takes place
     */
    public void exec(Environment e)
    {
        System.out.println(exp.eval(e));
    }

    /**
     * Writes code to MIPS that prints out an integer
     * 
     * @param e emitter
     */
    public void compile(Emitter e)
    {
        exp.compile(e);
        e.emit("move $a0, $v0");
        e.emit("li $v0 1");
        e.emit("syscall        # print number");
        e.emit("li $v0, 11");
        e.emit("li $a0, 10");
        e.emit("syscall        # print newline");
    }
}